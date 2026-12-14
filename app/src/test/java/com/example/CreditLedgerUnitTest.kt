package com.example

import com.example.data.backup.BackupCustomer
import com.example.data.backup.BackupJsonCodec
import com.example.data.backup.BackupTransaction
import com.example.data.backup.LedgerBackup
import com.example.util.BanglaFormatters
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CreditLedgerUnitTest {

    @Test
    fun banglaDigitsAndTakaFormattingWorkCorrectly() {
        assertEquals("৳০", BanglaFormatters.formatTaka(0L))
        assertEquals("৳৪৫০", BanglaFormatters.formatTaka(450L))
        assertEquals("৳১,৫০০", BanglaFormatters.formatTaka(1500L))
        assertEquals("৳১,২৫,০০০", BanglaFormatters.formatTaka(125000L))

        assertEquals(2500L, BanglaFormatters.parseTakaAmount("২,৫০০"))
        assertEquals(2500L, BanglaFormatters.parseTakaAmount("2500"))
        assertEquals(500L, BanglaFormatters.parseTakaAmount("৳৫০০"))
        assertNull(BanglaFormatters.parseTakaAmount("0"))
        assertNull(BanglaFormatters.parseTakaAmount("-50"))
        assertNull(BanglaFormatters.parseTakaAmount("abc"))
    }

    @Test
    fun bangladeshiPhoneAndWhatsAppReminderAreFormattedProperly() {
        assertEquals("8801711234567", BanglaFormatters.normalizePhoneForWhatsApp("01711-234567"))
        assertEquals("8801711234567", BanglaFormatters.normalizePhoneForWhatsApp("০১৭১১-২৩৪৫৬৭"))
        assertEquals("8801819456789", BanglaFormatters.normalizePhoneForWhatsApp("+8801819456789"))

        val msgWithShop = BanglaFormatters.buildWhatsAppReminderMessage(
            customerName = "করিম উদ্দিন",
            dueAmount = 2850L,
            shopName = "মদিনা স্টোর"
        )
        assertTrue(msgWithShop.contains("করিম উদ্দিন"))
        assertTrue(msgWithShop.contains("মদিনা স্টোর"))
        assertTrue(msgWithShop.contains("৳২,৮৫০"))

        val msgNoShop = BanglaFormatters.buildWhatsAppReminderMessage(
            customerName = "রহিমা বেগম",
            dueAmount = 1900L,
            shopName = ""
        )
        assertTrue(msgNoShop.contains("রহিমা বেগম"))
        assertTrue(msgNoShop.contains("৳১,৯০০"))

        val waUrl = BanglaFormatters.buildWhatsAppUrl("01711234567", msgWithShop)
        assertTrue(waUrl.startsWith("https://wa.me/8801711234567?text="))

        assertEquals("৳1,500", BanglaFormatters.formatTaka(1500L, com.example.util.AppLanguage.ENGLISH))
        val enMsg = BanglaFormatters.buildWhatsAppReminderMessage(
            customerName = "Karim",
            dueAmount = 1500L,
            shopName = "Madina Store",
            language = com.example.util.AppLanguage.ENGLISH
        )
        assertTrue(enMsg.contains("Karim"))
        assertTrue(enMsg.contains("Madina Store"))
        assertTrue(enMsg.contains("৳1,500"))
    }

    @Test
    fun backupJsonCodecRoundTripPreservesBanglaCustomersAndTransactions() {
        val backup = LedgerBackup(
            version = 1,
            exportedAt = 1765700000000L,
            shopName = "বিসমিল্লাহ স্টোর",
            customers = listOf(
                BackupCustomer(
                    name = "করিম উদ্দিন",
                    phone = "01711234567",
                    createdAt = 1765600000000L,
                    transactions = listOf(
                        BackupTransaction(
                            type = "CREDIT",
                            amount = 1500L,
                            transactionDate = 1765650000000L,
                            note = "চাল ও ডাল"
                        ),
                        BackupTransaction(
                            type = "PAYMENT",
                            amount = 500L,
                            transactionDate = 1765690000000L,
                            note = "নগদ"
                        )
                    )
                )
            )
        )

        val json = BackupJsonCodec.encode(backup)
        val decoded = BackupJsonCodec.decode(json).getOrThrow()

        assertEquals(1, decoded.version)
        assertEquals("বিসমিল্লাহ স্টোর", decoded.shopName)
        assertEquals(1, decoded.customers.size)
        assertEquals("করিম উদ্দিন", decoded.customers.first().name)
        assertEquals(2, decoded.customers.first().transactions.size)
        assertEquals("চাল ও ডাল", decoded.customers.first().transactions.first().note)
    }
}
