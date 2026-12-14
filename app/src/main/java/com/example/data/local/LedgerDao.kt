package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LedgerDao {

    @Query(
        """
        SELECT 
            c.id,
            c.name,
            c.phone,
            c.createdAt,
            COALESCE(SUM(CASE 
                WHEN t.type = 'CREDIT' THEN t.amount 
                WHEN t.type = 'PAYMENT' THEN -t.amount 
                ELSE 0 
            END), 0) AS totalDue,
            MAX(t.transactionDate) AS lastTransactionAt
        FROM customers c
        LEFT JOIN transactions t ON c.id = t.customerId
        GROUP BY c.id
        ORDER BY totalDue DESC, c.name COLLATE NOCASE ASC
        """
    )
    fun observeCustomerSummaries(): Flow<List<CustomerSummary>>

    @Query(
        """
        SELECT 
            c.id,
            c.name,
            c.phone,
            c.createdAt,
            COALESCE(SUM(CASE 
                WHEN t.type = 'CREDIT' THEN t.amount 
                WHEN t.type = 'PAYMENT' THEN -t.amount 
                ELSE 0 
            END), 0) AS totalDue,
            MAX(t.transactionDate) AS lastTransactionAt
        FROM customers c
        LEFT JOIN transactions t ON c.id = t.customerId
        WHERE c.id = :customerId
        GROUP BY c.id
        """
    )
    fun observeCustomerSummary(customerId: Long): Flow<CustomerSummary?>

    @Query(
        """
        SELECT * FROM transactions 
        WHERE customerId = :customerId 
        ORDER BY transactionDate DESC, createdAt DESC, id DESC
        """
    )
    fun observeTransactionsForCustomer(customerId: Long): Flow<List<TransactionEntity>>

    @Query(
        """
        SELECT COALESCE(SUM(CASE 
            WHEN type = 'CREDIT' THEN amount 
            WHEN type = 'PAYMENT' THEN -amount 
            ELSE 0 
        END), 0) FROM transactions
        """
    )
    fun observeTotalDueAll(): Flow<Long>

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0) FROM transactions
        WHERE type = 'CREDIT' AND transactionDate BETWEEN :startOfDay AND :endOfDay
        """
    )
    fun observeTodayCredit(startOfDay: Long, endOfDay: Long): Flow<Long>

    @Query(
        """
        SELECT COALESCE(SUM(amount), 0) FROM transactions
        WHERE type = 'PAYMENT' AND transactionDate BETWEEN :startOfDay AND :endOfDay
        """
    )
    fun observeTodayPayment(startOfDay: Long, endOfDay: Long): Flow<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomer(customer: CustomerEntity): Long

    @Update
    suspend fun updateCustomer(customer: CustomerEntity)

    @Query("DELETE FROM customers WHERE id = :customerId")
    suspend fun deleteCustomerById(customerId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransactions(transactions: List<TransactionEntity>)

    @Query("DELETE FROM transactions WHERE id = :transactionId")
    suspend fun deleteTransactionById(transactionId: Long)

    @Query("SELECT COUNT(*) FROM customers")
    suspend fun getCustomerCount(): Int

    @Query("SELECT * FROM customers ORDER BY id ASC")
    suspend fun getAllCustomersOnce(): List<CustomerEntity>

    @Query("SELECT * FROM transactions ORDER BY transactionDate ASC, id ASC")
    suspend fun getAllTransactionsOnce(): List<TransactionEntity>

    @Query("SELECT * FROM transactions WHERE customerId = :customerId")
    suspend fun getTransactionsForCustomerOnce(customerId: Long): List<TransactionEntity>

    @Query("DELETE FROM transactions")
    suspend fun deleteAllTransactions()

    @Query("DELETE FROM customers")
    suspend fun deleteAllCustomers()

    @Transaction
    suspend fun replaceLedgerData(items: List<Pair<CustomerEntity, List<TransactionEntity>>>) {
        deleteAllTransactions()
        deleteAllCustomers()
        for ((customer, txs) in items) {
            val newId = insertCustomer(customer.copy(id = 0L))
            if (txs.isNotEmpty()) {
                insertTransactions(txs.map { it.copy(id = 0L, customerId = newId) })
            }
        }
    }
}
