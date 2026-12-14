package com.example.util

import java.net.URLEncoder
import java.util.Calendar
import kotlin.math.abs

object BanglaFormatters {

    private val banglaDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    private val banglaMonths = arrayOf(
        "জানুয়ারি", "ফেব্রুয়ারি", "মার্চ", "এপ্রিল", "মে", "জুন",
        "জুলাই", "আগস্ট", "সেপ্টেম্বর", "অক্টোবর", "নভেম্বর", "ডিসেম্বর"
    )
    private val englishMonths = arrayOf(
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    )

    fun toBanglaDigits(input: String): String {
        val sb = StringBuilder(input.length)
        for (ch in input) {
            if (ch in '0'..'9') {
                sb.append(banglaDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun toAsciiDigits(input: String): String {
        val sb = StringBuilder(input.length)
        for (ch in input) {
            val idx = banglaDigits.indexOf(ch)
            if (idx >= 0) {
                sb.append(('0'.code + idx).toChar())
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun parseTakaAmount(input: String): Long? {
        val cleaned = toAsciiDigits(input)
            .replace("৳", "")
            .replace(",", "")
            .replace(" ", "")
            .trim()
        if (cleaned.isEmpty()) return null
        val value = cleaned.toLongOrNull() ?: return null
        return if (value > 0L) value else null
    }

    fun formatIndianGrouping(number: Long, language: AppLanguage = AppLanguage.BANGLA): String {
        val absVal = abs(number)
        val raw = absVal.toString()
        val grouped = if (raw.length <= 3) {
            raw
        } else {
            val lastThree = raw.takeLast(3)
            val rest = raw.dropLast(3)
            val groupedRest = StringBuilder()
            var count = 0
            for (i in rest.length - 1 downTo 0) {
                groupedRest.append(rest[i])
                count++
                if (count % 2 == 0 && i != 0) {
                    groupedRest.append(',')
                }
            }
            "${groupedRest.reverse()},$lastThree"
        }
        return if (language == AppLanguage.BANGLA) toBanglaDigits(grouped) else grouped
    }

    fun formatTaka(amount: Long, language: AppLanguage = AppLanguage.BANGLA): String {
        val prefix = if (amount < 0L) "-৳" else "৳"
        return "$prefix${formatIndianGrouping(amount, language)}"
    }

    fun formatCount(count: Int, language: AppLanguage = AppLanguage.BANGLA): String {
        val raw = count.toString()
        return if (language == AppLanguage.BANGLA) toBanglaDigits(raw) else raw
    }

    fun formatPhoneDisplay(phone: String, language: AppLanguage = AppLanguage.BANGLA): String {
        return if (language == AppLanguage.BANGLA) toBanglaDigits(phone) else toAsciiDigits(phone)
    }

    fun formatBanglaDate(epochMillis: Long, language: AppLanguage = AppLanguage.BANGLA): String {
        val cal = Calendar.getInstance().apply { timeInMillis = epochMillis }
        val dayRaw = cal.get(Calendar.DAY_OF_MONTH).toString()
        val yearRaw = cal.get(Calendar.YEAR).toString()
        val monthIndex = cal.get(Calendar.MONTH)
        return if (language == AppLanguage.BANGLA) {
            "${toBanglaDigits(dayRaw)} ${banglaMonths[monthIndex]}, ${toBanglaDigits(yearRaw)}"
        } else {
            "$dayRaw ${englishMonths[monthIndex]}, $yearRaw"
        }
    }

    fun isSameDay(millisA: Long, millisB: Long): Boolean {
        val calA = Calendar.getInstance().apply { timeInMillis = millisA }
        val calB = Calendar.getInstance().apply { timeInMillis = millisB }
        return calA.get(Calendar.YEAR) == calB.get(Calendar.YEAR) &&
            calA.get(Calendar.DAY_OF_YEAR) == calB.get(Calendar.DAY_OF_YEAR)
    }

    fun todayStartMillis(nowMillis: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance().apply {
            timeInMillis = nowMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    fun todayEndMillis(nowMillis: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance().apply {
            timeInMillis = todayStartMillis(nowMillis)
            add(Calendar.DAY_OF_YEAR, 1)
            add(Calendar.MILLISECOND, -1)
        }
        return cal.timeInMillis
    }

    fun normalizePhoneInput(phone: String): String {
        val ascii = toAsciiDigits(phone).trim()
        val sb = StringBuilder()
        for (ch in ascii) {
            if (ch.isDigit() || (ch == '+' && sb.isEmpty())) {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun normalizePhoneForWhatsApp(phone: String): String {
        val digitsOnly = toAsciiDigits(phone).filter { it.isDigit() }
        return when {
            digitsOnly.startsWith("880") -> digitsOnly
            digitsOnly.startsWith("01") && digitsOnly.length == 11 -> "88$digitsOnly"
            digitsOnly.startsWith("1") && digitsOnly.length == 10 -> "880$digitsOnly"
            else -> digitsOnly
        }
    }

    fun buildWhatsAppReminderMessage(
        customerName: String,
        dueAmount: Long,
        shopName: String,
        language: AppLanguage = AppLanguage.BANGLA
    ): String {
        return if (language == AppLanguage.BANGLA) {
            val shopLine = if (shopName.isNotBlank()) "${shopName.trim()} থেকে বলছি। " else ""
            "আসসালামু আলাইকুম $customerName,\n${shopLine}আপনার বর্তমান বাকি ${formatTaka(dueAmount, AppLanguage.BANGLA)}। সুবিধা মতো পরিশোধ করে দিলে খুব উপকার হতো। ধন্যবাদ।"
        } else {
            val shopLine = if (shopName.isNotBlank()) "This is from ${shopName.trim()}. " else ""
            "Assalamu Alaikum $customerName,\n${shopLine}Your current due balance is ${formatTaka(dueAmount, AppLanguage.ENGLISH)}. Please pay at your convenience. Thank you."
        }
    }

    fun buildWhatsAppUrl(phone: String, message: String): String {
        val waPhone = normalizePhoneForWhatsApp(phone)
        val encodedMsg = URLEncoder.encode(message, "UTF-8")
        return "https://wa.me/$waPhone?text=$encodedMsg"
    }
}
