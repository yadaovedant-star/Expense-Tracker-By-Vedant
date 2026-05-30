package com.vedu.smartexpensetracker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vedu.smartexpensetracker.ui.theme.SmartExpenseTrackerTheme

class AddExpenseActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AddExpenseScreen(onSave = { amount, category, date ->
                        // ✅ Save expense in SharedPreferences
                        val sharedPref = getSharedPreferences("Expenses", MODE_PRIVATE)
                        val editor = sharedPref.edit()
                        val existing = sharedPref.getStringSet("expenseList", mutableSetOf()) ?: mutableSetOf()
                        existing.add("$amount|$category|$date")
                        editor.putStringSet("expenseList", existing)
                        editor.apply()

                        Toast.makeText(this, "Expense Saved!", Toast.LENGTH_SHORT).show()
                        finish() // return to Dashboard

                    })
                }
            }
        }
    }
}

@Composable
fun AddExpenseScreen(onSave: (String, String, String) -> Unit) {
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Add New Expense", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount (₹)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Date (dd/mm/yyyy)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (amount.isNotEmpty() && category.isNotEmpty() && date.isNotEmpty()) {
                    onSave(amount, category, date)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Expense")
        }
    }
}
