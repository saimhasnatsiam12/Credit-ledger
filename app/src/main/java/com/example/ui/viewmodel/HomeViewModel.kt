package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.CustomerSummary
import com.example.data.local.DailySummary
import com.example.data.repository.LedgerRepository
import com.example.util.AppLanguage
import com.example.util.BanglaFormatters
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = true,
    val dailySummary: DailySummary = DailySummary(),
    val customers: List<CustomerSummary> = emptyList(),
    val totalCustomerCount: Int = 0,
    val searchQuery: String = "",
    val appLanguage: AppLanguage = AppLanguage.BANGLA
)

class HomeViewModel(
    private val repository: LedgerRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<HomeUiState> = combine(
        repository.observeDailySummary(),
        repository.observeCustomerSummaries(),
        searchQuery,
        repository.appLanguage
    ) { summary, allCustomers, query, language ->
        val trimmed = query.trim()
        val asciiQuery = BanglaFormatters.toAsciiDigits(trimmed)
        val filtered = if (trimmed.isEmpty()) {
            allCustomers
        } else {
            allCustomers.filter { customer ->
                customer.name.contains(trimmed, ignoreCase = true) ||
                    customer.phone.contains(asciiQuery, ignoreCase = true) ||
                    BanglaFormatters.toBanglaDigits(customer.phone).contains(trimmed)
            }
        }
        HomeUiState(
            isLoading = false,
            dailySummary = summary,
            customers = filtered,
            totalCustomerCount = allCustomers.size,
            searchQuery = query,
            appLanguage = language
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSampleDataSeeded()
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun toggleLanguage() {
        val next = uiState.value.appLanguage.toggled()
        viewModelScope.launch {
            repository.setAppLanguage(next)
        }
    }

    fun addCustomer(
        name: String,
        phone: String,
        openingDue: Long?,
        openingNote: String,
        onAdded: (Long) -> Unit = {}
    ) {
        viewModelScope.launch {
            val id = repository.addCustomer(
                name = name,
                phone = phone,
                openingDue = openingDue,
                openingNote = openingNote
            )
            onAdded(id)
        }
    }

    class Factory(private val repository: LedgerRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            HomeViewModel(repository) as T
    }
}
