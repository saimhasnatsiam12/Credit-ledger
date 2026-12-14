package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.util.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.ledgerDataStore: DataStore<Preferences> by preferencesDataStore(name = "ledger_prefs")

class LedgerPreferences(private val context: Context) {

    private object Keys {
        val SHOP_NAME = stringPreferencesKey("shop_name")
        val SAMPLE_SEEDED = booleanPreferencesKey("sample_seeded")
        val DEMO_CLEARED_V2 = booleanPreferencesKey("demo_cleared_v2")
        val APP_LANGUAGE = stringPreferencesKey("app_language")
    }

    val shopName: Flow<String> = context.ledgerDataStore.data.map { prefs ->
        prefs[Keys.SHOP_NAME] ?: ""
    }

    val appLanguage: Flow<AppLanguage> = context.ledgerDataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.APP_LANGUAGE])
    }

    suspend fun getShopNameOnce(): String = shopName.first()

    suspend fun setShopName(name: String) {
        context.ledgerDataStore.edit { prefs ->
            prefs[Keys.SHOP_NAME] = name.trim()
        }
    }

    suspend fun setAppLanguage(language: AppLanguage) {
        context.ledgerDataStore.edit { prefs ->
            prefs[Keys.APP_LANGUAGE] = language.code
        }
    }

    suspend fun isSampleSeeded(): Boolean =
        context.ledgerDataStore.data.map { prefs -> prefs[Keys.SAMPLE_SEEDED] ?: false }.first()

    suspend fun markSampleSeeded() {
        context.ledgerDataStore.edit { prefs ->
            prefs[Keys.SAMPLE_SEEDED] = true
        }
    }

    suspend fun isDemoClearedV2(): Boolean =
        context.ledgerDataStore.data.map { prefs -> prefs[Keys.DEMO_CLEARED_V2] ?: false }.first()

    suspend fun markDemoClearedV2() {
        context.ledgerDataStore.edit { prefs ->
            prefs[Keys.DEMO_CLEARED_V2] = true
            prefs[Keys.SAMPLE_SEEDED] = true
        }
    }
}
