package com.vedu.smartexpensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.vedu.smartexpensetracker.ui.theme.SmartExpenseTrackerTheme

// Simple data class for category totals
data class CategoryExpense(val category: String, val amount: Float)

class AnalyticsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // ✅ Load saved expenses from SharedPreferences
                    val sharedPref = getSharedPreferences("Expenses", MODE_PRIVATE)
                    val saved = sharedPref.getStringSet("expenseList", emptySet()) ?: emptySet()

                    // ✅ Group by category and sum amounts (use Double for sumOf)
                    val expensesByCategory = saved.groupBy {
                        it.split("|")[1] // category
                    }.map { entry ->
                        val total = entry.value.sumOf {
                            val parts = it.split("|")
                            parts[0].toDoubleOrNull() ?: 0.0
                        }
                        CategoryExpense(entry.key, total.toFloat()) // convert to Float for chart
                    }

                    AnalyticsScreen(expensesByCategory)
                }
            }
        }


    }
}

@Composable
fun AnalyticsScreen(expenses: List<CategoryExpense>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Expense Analytics", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(24.dp))

        PieChart(expenses)
    }
}

@Composable
fun PieChart(expenses: List<CategoryExpense>) {
    val total = expenses.sumOf { it.amount.toDouble() }.toFloat()
    var startAngle = 0f

    val colors = listOf(Color.Red, Color.Blue, Color.Green, Color.Magenta)

    Canvas(modifier = Modifier.size(250.dp)) {
        expenses.forEachIndexed { index, expense ->
            val sweepAngle = (expense.amount / total) * 360f
            drawArc(
                color = colors[index % colors.size],
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true,
                size = size
            )
            startAngle += sweepAngle
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Legend
    expenses.forEachIndexed { index, expense ->
        Row(modifier = Modifier.padding(4.dp)) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .padding(end = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawRect(colors[index % colors.size])
                }
            }
            Text("${expense.category}: ₹${expense.amount}")
        }
    }
}
