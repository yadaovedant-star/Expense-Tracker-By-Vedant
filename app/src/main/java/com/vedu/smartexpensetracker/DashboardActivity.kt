package com.vedu.smartexpensetracker

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vedu.smartexpensetracker.ui.theme.SmartExpenseTrackerTheme

class DashboardActivity : ComponentActivity() {
    private var username: String = "User"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ✅ Save username once
        username = intent.getStringExtra("username") ?: "User"
    }

    override fun onResume() {
        super.onResume()

        // ✅ Load total expense fresh each time
        val sharedPref = getSharedPreferences("Expenses", MODE_PRIVATE)
        val saved = sharedPref.getStringSet("expenseList", emptySet()) ?: emptySet()
        val totalExpense = saved.sumOf {
            val parts = it.split("|")
            parts[0].toDoubleOrNull() ?: 0.0
        }

        setContent {
            SmartExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DashboardScreen(
                        username = username,
                        totalExpense = totalExpense,
                        onAddExpenseClick = { startActivity(Intent(this, AddExpenseActivity::class.java)) },
                        onViewExpensesClick = { startActivity(Intent(this, ExpenseListActivity::class.java)) },
                        onAnalyticsClick = { startActivity(Intent(this, AnalyticsActivity::class.java)) }
                    )
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(
    username: String,
    totalExpense: Double,
    onAddExpenseClick: () -> Unit,
    onViewExpensesClick: () -> Unit,
    onAnalyticsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome $username to Smart Tracker by Vedant",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Total Expense: ₹$totalExpense",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onAddExpenseClick, modifier = Modifier.fillMaxWidth()) {
            Text("Add New Expense")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onViewExpensesClick, modifier = Modifier.fillMaxWidth()) {
            Text("View All Expenses")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onAnalyticsClick, modifier = Modifier.fillMaxWidth()) {
            Text("View Analytics")
        }
    }
}
