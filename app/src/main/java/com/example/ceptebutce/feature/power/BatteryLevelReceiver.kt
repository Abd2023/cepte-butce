package com.example.ceptebutce.feature.power

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object BatteryState {
    private val _isLowPowerMode = MutableStateFlow(false)
    val isLowPowerMode = _isLowPowerMode.asStateFlow()

    fun setLowPower(isLow: Boolean) {
        _isLowPowerMode.value = isLow
    }
}

class BatteryLevelReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BATTERY_LOW) {
            BatteryState.setLowPower(true)
            Toast.makeText(context, "Pil Düşük! Güç Tasarrufu Modu Açıldı.", Toast.LENGTH_LONG).show()
        } else if (intent.action == Intent.ACTION_BATTERY_OKAY) {
            BatteryState.setLowPower(false)
        }
    }
}
