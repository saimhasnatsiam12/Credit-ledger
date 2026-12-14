package com.example

import android.app.Application
import com.example.data.local.LedgerDatabase
import com.example.data.local.LedgerPreferences
import com.example.data.repository.LedgerRepository

class CreditLedgerApp : Application() {
    val repository: LedgerRepository by lazy {
        val db = LedgerDatabase.getInstance(this)
        val prefs = LedgerPreferences(this)
        LedgerRepository(db.ledgerDao(), prefs)
    }
}
