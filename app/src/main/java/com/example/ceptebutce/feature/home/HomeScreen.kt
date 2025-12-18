package com.example.ceptebutce.feature.home

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ceptebutce.data.repository.ExpenseRepository
import com.example.ceptebutce.feature.power.BatteryState
import com.example.ceptebutce.util.ShakeDetector
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    repository: ExpenseRepository,
    onAddClick: () -> Unit,
    isConnected: Boolean
) {
    val expenses by repository.allExpenses.collectAsState(initial = emptyList())
    val totalExpense by repository.totalExpense.collectAsState(initial = 0.0)
    val isLowBattery by BatteryState.isLowPowerMode.collectAsState()
    
    var dollarRate by remember { mutableStateOf(0.0) }
    var isPrivateMode by remember { mutableStateOf(false) } // Shake toggles this

    // Sensor Logic
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }
    
    DisposableEffect(Unit) {
        val detector = ShakeDetector {
            isPrivateMode = !isPrivateMode
        }
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        sensorManager.registerListener(detector, accelerometer, SensorManager.SENSOR_DELAY_UI)
        onDispose {
            sensorManager.unregisterListener(detector)
        }
    }

    // Fetch Rate if online
    LaunchedEffect(isConnected) {
        if (isConnected) {
            dollarRate = repository.getUsdRate()
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Ekle")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            
            // Status Bar
            if (!isConnected) {
                Text("⚠️ İnternet Yok - Offline Mod", color = MaterialTheme.colorScheme.error)
            }
            if (isLowBattery) {
                Text("🔋 Güç Tasarrufu Modu", color = MaterialTheme.colorScheme.secondary)
            }

            Spacer(Modifier.height(16.dp))

            // Summary Card
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Toplam Harcama")
                    Text(
                        text = if (isPrivateMode) "**** TL" else "${totalExpense ?: 0.0} TL",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text("Dolar Kuru: $dollarRate TL")
                }
            }

            Spacer(Modifier.height(16.dp))

            Text("Son Harcamalar", style = MaterialTheme.typography.titleMedium)
            
            LazyColumn {
                items(expenses) { expense ->
                    ExpenseItem(expense)
                }
            }
        }
    }
}

@Composable
fun ExpenseItem(expense: com.example.ceptebutce.data.local.ExpenseEntity) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(modifier = Modifier.padding(16.dp)) {
            Column(modifier = Modifier.weight(1f)) {
                Text(expense.title, style = MaterialTheme.typography.bodyLarge)
                Text(expense.category, style = MaterialTheme.typography.bodySmall)
            }
            Column {
                Text("${expense.amount} TL")
                val dateStr = SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(expense.date))
                Text(dateStr, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
