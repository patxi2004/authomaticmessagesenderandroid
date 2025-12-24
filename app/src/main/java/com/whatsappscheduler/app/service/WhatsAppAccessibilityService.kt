package com.whatsappscheduler.app.service

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.os.Handler
import android.os.Looper

class WhatsAppAccessibilityService : AccessibilityService() {
    
    private val handler = Handler(Looper.getMainLooper())
    private var shouldAutoSend = false
    
    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.packageName?.toString() != "com.whatsapp") return
        
        if (shouldAutoSend && event.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            // Wait a moment for the UI to settle
            handler.postDelayed({
                findAndClickSendButton()
            }, 1000)
        }
    }
    
    private fun findAndClickSendButton() {
        val rootNode = rootInActiveWindow ?: return
        
        // Try to find the send button by content description or text
        val sendButton = findNodeByContentDescription(rootNode, "Send") 
            ?: findNodeByText(rootNode, "Send")
            ?: findNodeByResourceId(rootNode, "com.whatsapp:id/send")
        
        if (sendButton != null && sendButton.isClickable) {
            sendButton.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            shouldAutoSend = false // Reset after sending
            
            // Close WhatsApp after a moment
            handler.postDelayed({
                performGlobalAction(GLOBAL_ACTION_BACK)
                performGlobalAction(GLOBAL_ACTION_HOME)
            }, 500)
        }
        
        rootNode.recycle()
    }
    
    private fun findNodeByContentDescription(node: AccessibilityNodeInfo, text: String): AccessibilityNodeInfo? {
        if (node.contentDescription?.toString()?.contains(text, ignoreCase = true) == true) {
            return node
        }
        
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findNodeByContentDescription(child, text)
            if (result != null) return result
        }
        
        return null
    }
    
    private fun findNodeByText(node: AccessibilityNodeInfo, text: String): AccessibilityNodeInfo? {
        if (node.text?.toString()?.contains(text, ignoreCase = true) == true) {
            return node
        }
        
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findNodeByText(child, text)
            if (result != null) return result
        }
        
        return null
    }
    
    private fun findNodeByResourceId(node: AccessibilityNodeInfo, resourceId: String): AccessibilityNodeInfo? {
        if (node.viewIdResourceName == resourceId) {
            return node
        }
        
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val result = findNodeByResourceId(child, resourceId)
            if (result != null) return result
        }
        
        return null
    }
    
    override fun onInterrupt() {
        // Handle interruption
    }
    
    override fun onServiceConnected() {
        super.onServiceConnected()
        // Service is ready
    }
    
    companion object {
        fun enableAutoSend() {
            instance?.shouldAutoSend = true
        }
        
        private var instance: WhatsAppAccessibilityService? = null
    }
    
    init {
        instance = this
    }
}
