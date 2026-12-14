package com.example.data.backup

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

@JsonClass(generateAdapter = true)
data class BackupTransaction(
    val type: String,
    val amount: Long,
    val transactionDate: Long,
    val note: String = ""
)

@JsonClass(generateAdapter = true)
data class BackupCustomer(
    val name: String,
    val phone: String,
    val createdAt: Long,
    val transactions: List<BackupTransaction> = emptyList()
)

@JsonClass(generateAdapter = true)
data class LedgerBackup(
    val version: Int = 1,
    val exportedAt: Long,
    val shopName: String = "",
    val customers: List<BackupCustomer>
)

object BackupJsonCodec {
    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val adapter = moshi.adapter(LedgerBackup::class.java).indent("  ")

    fun encode(backup: LedgerBackup): String = adapter.toJson(backup)

    fun decode(json: String): Result<LedgerBackup> = runCatching {
        val parsed = adapter.fromJson(json) ?: error("Empty backup payload")
        require(parsed.version >= 1) { "Unsupported backup version" }
        parsed
    }
}
