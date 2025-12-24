package com.whatsappscheduler.app.utils

import android.content.Context
import android.provider.Settings

object AccessibilityUtils {
    
    fun isAccessibilityServiceEnabled(context: Context): Boolean {
        val expectedServiceName = "${context.packageName}/${context.packageName}.service.WhatsAppAccessibilityService"
        
        val enabledServices = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        )
        
        return enabledServices?.contains(expectedServiceName) == true
    }
}
