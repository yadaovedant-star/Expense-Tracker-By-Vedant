package com.vedu.smartexpensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vedu.smartexpensetracker.ui.theme.SmartExpenseTrackerTheme

// Simple data class for an expense
data class Expense(val amount: String, val category: String, val date: String)

class ExpenseListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // For now, we’ll use dummy data (later: load from SharedPreferences/Room DB)
                    // ✅ Load saved expenses from SharedPreferences
                    val sharedPref = getSharedPreferences("Expenses", MODE_PRIVATE)
                    val saved = sharedPref.getStringSet("expenseList", emptySet()) ?: emptySet()
                    val expenses = saved.map {
                        val parts = it.split("|")
                        Expense(parts[0], parts[1], parts[2])
                    }

                    ExpenseListScreen(expenses)
                }
            }
        }
    }
}

@Composable
fun ExpenseListScreen(expenses: List<Expense>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("All Expenses", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(expenses) { expense ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Amount: ₹${expense.amount}", style = MaterialTheme.typography.bodyLarge)
                        Text("Category: ${expense.category}", style = MaterialTheme.typography.bodyMedium)
                        Text("Date: ${expense.date}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
