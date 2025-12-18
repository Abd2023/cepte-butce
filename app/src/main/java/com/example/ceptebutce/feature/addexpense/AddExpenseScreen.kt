package com.example.ceptebutce.feature.addexpense

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ceptebutce.data.local.ExpenseEntity
import com.example.ceptebutce.data.repository.ExpenseRepository
import com.example.ceptebutce.util.CategoryPredictor
import kotlinx.coroutines.launch

@Composable
fun AddExpenseScreen(
    repository: ExpenseRepository,
    onExpenseAdded: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Yeni Harcama Ekle")
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = title, 
            onValueChange = { 
                title = it
                // AI prediction trigger
                if (it.length > 3) {
                    category = CategoryPredictor.predictCategory(it)
                }
            }, 
            label = { Text("Açıklama (Örn: Market)") }
        )
        
        OutlinedTextField(
            value = amount, 
            onValueChange = { amount = it }, 
            label = { Text("Tutar") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        
        OutlinedTextField(
            value = category, 
            onValueChange = { category = it }, 
            label = { Text("Kategori (Otomatik)") }
        )
        
        Spacer(Modifier.height(16.dp))
        
        Button(onClick = {
            scope.launch {
                val expense = ExpenseEntity(
                    title = title,
                    amount = amount.toDoubleOrNull() ?: 0.0,
                    category = category,
                    date = System.currentTimeMillis(),
                    type = "EXPENSE"
                )
                repository.addExpense(expense)
                onExpenseAdded()
            }
        }) {
            Text("Kaydet")
        }
    }
}
