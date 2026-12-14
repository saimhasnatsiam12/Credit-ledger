package com.example.data.repository

import com.example.data.backup.BackupCustomer
import com.example.data.backup.BackupJsonCodec
import com.example.data.backup.BackupTransaction
import com.example.data.backup.LedgerBackup
import com.example.data.local.CustomerEntity
import com.example.data.local.CustomerSummary
import com.example.data.local.DailySummary
import com.example.data.local.LedgerDao
import com.example.data.local.LedgerPreferences
import com.example.data.local.TransactionEntity
import com.example.data.local.TransactionType
import com.example.util.AppLanguage
import com.example.util.BanglaFormatters
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class LedgerRepository(
    private val dao: LedgerDao,
    private val preferences: LedgerPreferences
) {

    val shopName: Flow<String> = preferences.shopName
    val appLanguage: Flow<AppLanguage> = preferences.appLanguage

    suspend fun setAppLanguage(language: AppLanguage) {
        preferences.setAppLanguage(language)
    }

    fun observeCustomerSummaries(): Flow<List<CustomerSummary>> = dao.observeCustomerSummaries()

    fun observeCustomerSummary(customerId: Long): Flow<CustomerSummary?> =
        dao.observeCustomerSummary(customerId)

    fun observeTransactionsForCustomer(customerId: Long): Flow<List<TransactionEntity>> =
        dao.observeTransactionsForCustomer(customerId)

    fun observeDailySummary(nowMillis: Long = System.currentTimeMillis()): Flow<DailySummary> {
        val start = BanglaFormatters.todayStartMillis(nowMillis)
        val end = BanglaFormatters.todayEndMillis(nowMillis)
        return combine(
            dao.observeTotalDueAll(),
            dao.observeTodayCredit(start, end),
            dao.observeTodayPayment(start, end)
        ) { totalDue, todayCredit, todayPayment ->
            DailySummary(
                totalDueAll = totalDue,
                todayCredit = todayCredit,
                todayPayment = todayPayment
            )
        }
    }

    suspend fun ensureSampleDataSeeded() {
        if (preferences.isSampleSeeded()) return
        if (dao.getCustomerCount() > 0) {
            preferences.markSampleSeeded()
            return
        }

        val now = System.currentTimeMillis()
        val dayMs = 24L * 60L * 60L * 1000L

        val samples = listOf(
            CustomerEntity(name = "করিম উদ্দিন", phone = "01711234567", createdAt = now - 5 * dayMs) to listOf(
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 2200L,
                    transactionDate = now - 4 * dayMs,
                    note = "চাল, ডাল ও সয়াবিন তেল",
                    createdAt = now - 4 * dayMs
                ),
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.PAYMENT,
                    amount = 1000L,
                    transactionDate = now - 2 * dayMs,
                    note = "নগদ পরিশোধ",
                    createdAt = now - 2 * dayMs
                ),
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 1650L,
                    transactionDate = now,
                    note = "মাসিক মুদি বাজার",
                    createdAt = now
                )
            ),
            CustomerEntity(name = "রহিমা বেগম", phone = "01819456789", createdAt = now - 4 * dayMs) to listOf(
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 2400L,
                    transactionDate = now - 3 * dayMs,
                    note = "আটা, চিনি ও গুঁড়া দুধ",
                    createdAt = now - 3 * dayMs
                ),
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.PAYMENT,
                    amount = 500L,
                    transactionDate = now,
                    note = "নগদ জমা",
                    createdAt = now
                )
            ),
            CustomerEntity(name = "জামাল হোসেন", phone = "01912345678", createdAt = now - 6 * dayMs) to listOf(
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 1200L,
                    transactionDate = now - 5 * dayMs,
                    note = "চা পাতা ও বিস্কুট",
                    createdAt = now - 5 * dayMs
                )
            ),
            CustomerEntity(name = "সালমা আক্তার", phone = "01675890123", createdAt = now - 3 * dayMs) to listOf(
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 950L,
                    transactionDate = now - 1 * dayMs,
                    note = "সাবান, শ্যাম্পু ও তেল",
                    createdAt = now - 1 * dayMs
                ),
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.PAYMENT,
                    amount = 500L,
                    transactionDate = now,
                    note = "বিকাশ পরিশোধ",
                    createdAt = now
                )
            ),
            CustomerEntity(name = "রফিকুল ইসলাম", phone = "01552678901", createdAt = now - 7 * dayMs) to listOf(
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.CREDIT,
                    amount = 800L,
                    transactionDate = now - 6 * dayMs,
                    note = "নাস্তা ও কোমল পানীয়",
                    createdAt = now - 6 * dayMs
                ),
                TransactionEntity(
                    customerId = 0L,
                    type = TransactionType.PAYMENT,
                    amount = 800L,
                    transactionDate = now,
                    note = "সম্পূর্ণ পরিশোধ",
                    createdAt = now
                )
            )
        )

        dao.replaceLedgerData(samples)
        preferences.markSampleSeeded()
    }

    suspend fun addCustomer(
        name: String,
        phone: String,
        openingDue: Long?,
        openingNote: String
    ): Long {
        val now = System.currentTimeMillis()
        val cleanPhone = BanglaFormatters.normalizePhoneInput(phone)
        val customerId = dao.insertCustomer(
            CustomerEntity(
                name = name.trim(),
                phone = cleanPhone,
                createdAt = now
            )
        )
        if (openingDue != null && openingDue > 0L) {
            dao.insertTransaction(
                TransactionEntity(
                    customerId = customerId,
                    type = TransactionType.CREDIT,
                    amount = openingDue,
                    transactionDate = now,
                    note = openingNote.trim(),
                    createdAt = now
                )
            )
        }
        return customerId
    }

    suspend fun updateCustomer(customerId: Long, name: String, phone: String, createdAt: Long) {
        dao.updateCustomer(
            CustomerEntity(
                id = customerId,
                name = name.trim(),
                phone = BanglaFormatters.normalizePhoneInput(phone),
                createdAt = createdAt
            )
        )
    }

    suspend fun deleteCustomer(customerId: Long) {
        dao.deleteCustomerById(customerId)
    }

    suspend fun addTransaction(
        customerId: Long,
        type: TransactionType,
        amount: Long,
        transactionDate: Long,
        note: String
    ) {
        dao.insertTransaction(
            TransactionEntity(
                customerId = customerId,
                type = type,
                amount = amount,
                transactionDate = transactionDate,
                note = note.trim(),
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteTransaction(transactionId: Long) {
        dao.deleteTransactionById(transactionId)
    }

    suspend fun saveShopName(name: String) {
        preferences.setShopName(name)
    }

    suspend fun exportBackupJson(): String {
        val customers = dao.getAllCustomersOnce()
        val allTransactions = dao.getAllTransactionsOnce().groupBy { it.customerId }
        val shopName = preferences.getShopNameOnce()

        val payload = LedgerBackup(
            version = 1,
            exportedAt = System.currentTimeMillis(),
            shopName = shopName,
            customers = customers.map { customer ->
                val txs = allTransactions[customer.id].orEmpty().map { tx ->
                    BackupTransaction(
                        type = tx.type.name,
                        amount = tx.amount,
                        transactionDate = tx.transactionDate,
                        note = tx.note
                    )
                }
                BackupCustomer(
                    name = customer.name,
                    phone = customer.phone,
                    createdAt = customer.createdAt,
                    transactions = txs
                )
            }
        )
        return BackupJsonCodec.encode(payload)
    }

    fun parseBackupJson(json: String): Result<LedgerBackup> = BackupJsonCodec.decode(json)

    suspend fun restoreReplace(backup: LedgerBackup) {
        val items = backup.customers.map { bc ->
            val customer = CustomerEntity(
                name = bc.name.trim(),
                phone = BanglaFormatters.normalizePhoneInput(bc.phone),
                createdAt = bc.createdAt
            )
            val txs = bc.transactions.filter { it.amount > 0L }.map { bt ->
                TransactionEntity(
                    customerId = 0L,
                    type = parseType(bt.type),
                    amount = bt.amount,
                    transactionDate = bt.transactionDate,
                    note = bt.note.trim(),
                    createdAt = bt.transactionDate
                )
            }
            customer to txs
        }
        dao.replaceLedgerData(items)
        if (backup.shopName.isNotBlank()) {
            preferences.setShopName(backup.shopName)
        }
        preferences.markSampleSeeded()
    }

    suspend fun restoreMerge(backup: LedgerBackup) {
        val existingCustomers = dao.getAllCustomersOnce()
        for (bc in backup.customers) {
            val cleanPhone = BanglaFormatters.normalizePhoneInput(bc.phone)
            val cleanName = bc.name.trim()
            val match = existingCustomers.firstOrNull { existing ->
                (cleanPhone.isNotEmpty() && existing.phone == cleanPhone) ||
                    existing.name.equals(cleanName, ignoreCase = true)
            }
            val targetCustomerId = match?.id ?: dao.insertCustomer(
                CustomerEntity(
                    name = cleanName,
                    phone = cleanPhone,
                    createdAt = bc.createdAt
                )
            )
            val existingTxs = dao.getTransactionsForCustomerOnce(targetCustomerId)
            val toInsert = bc.transactions
                .filter { it.amount > 0L }
                .map { bt ->
                    TransactionEntity(
                        customerId = targetCustomerId,
                        type = parseType(bt.type),
                        amount = bt.amount,
                        transactionDate = bt.transactionDate,
                        note = bt.note.trim(),
                        createdAt = bt.transactionDate
                    )
                }
                .filterNot { candidate ->
                    existingTxs.any { existing ->
                        existing.type == candidate.type &&
                            existing.amount == candidate.amount &&
                            existing.transactionDate == candidate.transactionDate &&
                            existing.note == candidate.note
                    }
                }
            if (toInsert.isNotEmpty()) {
                dao.insertTransactions(toInsert)
            }
        }
        if (backup.shopName.isNotBlank() && preferences.getShopNameOnce().isBlank()) {
            preferences.setShopName(backup.shopName)
        }
        preferences.markSampleSeeded()
    }

    private fun parseType(raw: String): TransactionType =
        if (raw.equals("PAYMENT", ignoreCase = true)) TransactionType.PAYMENT else TransactionType.CREDIT
}
