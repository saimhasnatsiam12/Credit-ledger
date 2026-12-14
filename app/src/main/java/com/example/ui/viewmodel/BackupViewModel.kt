package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.backup.LedgerBackup
import com.example.data.repository.LedgerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BackupViewModel(
    private val repository: LedgerRepository
) : ViewModel() {

    val shopName: StateFlow<String> = repository.shopName
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )

    private val _pendingRestore = MutableStateFlow<LedgerBackup?>(null)
    val pendingRestore: StateFlow<LedgerBackup?> = _pendingRestore.asStateFlow()

    fun saveShopName(name: String) {
        viewModelScope.launch {
            repository.saveShopName(name)
        }
    }

    suspend fun createBackupJson(): String = repository.exportBackupJson()

    fun loadBackupJson(json: String): Result<LedgerBackup> {
        val result = repository.parseBackupJson(json)
        result.onSuccess { parsed ->
            _pendingRestore.value = parsed
        }
        return result
    }

    fun confirmReplaceRestore(onComplete: () -> Unit) {
        val backup = _pendingRestore.value ?: return
        viewModelScope.launch {
            repository.restoreReplace(backup)
            _pendingRestore.value = null
            onComplete()
        }
    }

    fun confirmMergeRestore(onComplete: () -> Unit) {
        val backup = _pendingRestore.value ?: return
        viewModelScope.launch {
            repository.restoreMerge(backup)
            _pendingRestore.value = null
            onComplete()
        }
    }

    fun dismissPendingRestore() {
        _pendingRestore.value = null
    }

    class Factory(private val repository: LedgerRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            BackupViewModel(repository) as T
    }
}
