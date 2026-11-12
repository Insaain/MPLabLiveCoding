package com.example.fcmdemo

import androidx.compose.runtime.mutableStateOf
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

val wert = mutableStateOf("")

class MyMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        message.data["wert"]?.let{wert.value = it}
    }
}