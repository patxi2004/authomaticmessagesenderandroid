package com.whatsappscheduler.app.utils

import android.content.ContentResolver
import android.database.Cursor
import android.provider.ContactsContract
import com.whatsappscheduler.app.data.Contact

object ContactUtils {
    
    fun getAllWhatsAppContacts(contentResolver: ContentResolver): List<Contact> {
        val contacts = mutableListOf<Contact>()
        val cursor: Cursor? = contentResolver.query(
            ContactsContract.Data.CONTENT_URI,
            arrayOf(
                ContactsContract.Data.DISPLAY_NAME,
                ContactsContract.CommonDataKinds.Phone.NUMBER,
                ContactsContract.CommonDataKinds.Phone.NORMALIZED_NUMBER
            ),
            ContactsContract.Data.MIMETYPE + " = ?",
            arrayOf(ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE),
            ContactsContract.Data.DISPLAY_NAME + " ASC"
        )
        
        cursor?.use {
            val nameIndex = it.getColumnIndex(ContactsContract.Data.DISPLAY_NAME)
            val numberIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
            val normalizedIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NORMALIZED_NUMBER)
            
            while (it.moveToNext()) {
                val name = if (nameIndex >= 0) it.getString(nameIndex) ?: "Unknown" else "Unknown"
                val number = if (numberIndex >= 0) it.getString(numberIndex) ?: "" else ""
                val normalized = if (normalizedIndex >= 0) it.getString(normalizedIndex) ?: number else number
                
                if (number.isNotEmpty()) {
                    contacts.add(
                        Contact(
                            name = name,
                            phoneNumber = number,
                            normalizedNumber = normalized.replace(Regex("[^0-9+]"), "")
                        )
                    )
                }
            }
        }
        
        return contacts.distinctBy { it.normalizedNumber }
    }
    
    fun filterContacts(contacts: List<Contact>, query: String): List<Contact> {
        if (query.isEmpty()) return contacts
        
        val lowerQuery = query.lowercase()
        return contacts.filter {
            it.name.lowercase().contains(lowerQuery) ||
            it.phoneNumber.contains(query) ||
            it.normalizedNumber.contains(query)
        }
    }
    
    fun formatPhoneNumber(number: String): String {
        // Simple formatting for display
        val cleaned = number.replace(Regex("[^0-9+]"), "")
        return if (cleaned.startsWith("+")) {
            cleaned
        } else {
            "+$cleaned"
        }
    }
}
