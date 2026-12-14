package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverter

enum class TransactionType {
    CREDIT,
    PAYMENT
}

class LedgerTypeConverters {
    @TypeConverter
    fun fromTransactionType(value: TransactionType): String = value.name

    @TypeConverter
    fun toTransactionType(value: String): TransactionType =
        runCatching { TransactionType.valueOf(value) }.getOrDefault(TransactionType.CREDIT)
}

@Entity(tableName = "customers")
data class CustomerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val phone: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = CustomerEntity::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["customerId"]), Index(value = ["transactionDate"])]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val customerId: Long,
    val type: TransactionType,
    val amount: Long,
    val transactionDate: Long,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

data class CustomerSummary(
    val id: Long,
    val name: String,
    val phone: String,
    val createdAt: Long,
    val totalDue: Long,
    val lastTransactionAt: Long?
)

data class DailySummary(
    val totalDueAll: Long = 0L,
    val todayCredit: Long = 0L,
    val todayPayment: Long = 0L
)
