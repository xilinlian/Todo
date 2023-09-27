package com.thoughtworks.todo.utils

import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class Utils {
    companion object {
        fun md5(s: String): String {
            val MD5 = "MD5"
            try {
                val digest = MessageDigest.getInstance(MD5)
                digest.update(s.toByteArray())
                val messageDigest = digest.digest()

                val hexString = StringBuilder()
                for (aMessageDigest in messageDigest) {
                    var h = Integer.toHexString(0xFF and aMessageDigest.toInt())
                    while (h.length < 2) h = "0$h"
                    hexString.append(h)
                }
                return hexString.toString()
            } catch (e: NoSuchAlgorithmException) {
                e.printStackTrace()
            }
            return ""
        }

        fun dateFormat(deadline: Calendar, pattern: String): String {
            return SimpleDateFormat(pattern, Locale.ENGLISH).format(deadline.time)
        }

        fun parseStringToDate(mmmDYyyy: String, date: String) =
            SimpleDateFormat(mmmDYyyy, Locale.ENGLISH).parse(date)!!

    }
}