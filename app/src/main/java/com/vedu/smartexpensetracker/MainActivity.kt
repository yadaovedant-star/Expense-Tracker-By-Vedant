package com.vedu.smartexpensetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vedu.smartexpensetracker.ui.theme.SmartExpenseTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartExpenseTrackerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LoginScreen(
                        onLoginClick = { username, password ->
                            if (username.isEmpty() || password.isEmpty()) {
                                Toast.makeText(
                                    this,
                                    "Please fill all fields",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                // ✅ Check credentials from SharedPreferences
                                val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
                                val savedUser = sharedPref.getString("username", "")
                                val savedPass = sharedPref.getString("password", "")

                                if (username == savedUser && password == savedPass) {
                                    Toast.makeText(
                                        this,
                                        "Login Successful!",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    // ✅ Pass username to DashboardActivity
                                    val intent = Intent(this, DashboardActivity::class.java)
                                    intent.putExtra("username", username)
                                    startActivity(intent)
                                } else {
                                    Toast.makeText(
                                        this,
                                        "Invalid credentials",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        },

                        onRegisterClick = {
                            startActivity(Intent(this, RegisterActivity::class.java))
                        }

                    )
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    onLoginClick: (String, String) -> Unit,
    onRegisterClick: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Smart Expense Tracker By Vedant",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onLoginClick(username, password) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = { onRegisterClick() }) {
            Text("New user? Register here")
        }
    }
}
