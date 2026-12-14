package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.CustomerSummary
import com.example.data.local.TransactionEntity
import com.example.data.local.TransactionType
import com.example.data.repository.LedgerRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CustomerDetailUiState(
    val isLoading: Boolean = true,
    val customer: CustomerSummary? = null,
    val transactions: List<TransactionEntity> = emptyList(),
    val shopName: String = ""
)

class CustomerDetailViewModel(
    private val customerId: Long,
    private val repository: LedgerRepository
) : ViewModel() {

    val uiState: StateFlow<CustomerDetailUiState> = combine(
        repository.observeCustomerSummary(customerId),
        repository.observeTransactionsForCustomer(customerId),
        repository.shopName
    ) { customer, transactions, shopName ->
        CustomerDetailUiState(
            isLoading = false,
            customer = customer,
            transactions = transactions,
            shopName = shopName
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CustomerDetailUiState()
    )

    fun addTransaction(
        type: TransactionType,
        amount: Long,
        transactionDate: Long,
        note: String
    ) {
        viewModelScope.launch {
            repository.addTransaction(
                customerId = customerId,
                type = type,
                amount = amount,
                transactionDate = transactionDate,
                note = note
            )
        }
    }

    fun deleteTransaction(transactionId: Long) {
        viewModelScope.launch {
            repository.deleteTransaction(transactionId)
        }
    }

    fun updateCustomer(name: String, phone: String) {
        val current = uiState.value.customer ?: return
        viewModelScope.launch {
            repository.updateCustomer(
                customerId = current.id,
                name = name,
                phone = phone,
                createdAt = current.createdAt
            )
        }
    }

    fun deleteCustomer(onDeleted: () -> Unit) {
        viewModelScope.launch {
            repository.deleteCustomer(customerId)
            onDeleted()
        }
    }

    class Factory(
        private val customerId: Long,
        private val repository: LedgerRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            CustomerDetailViewModel(customerId, repository) as T
    }
}
