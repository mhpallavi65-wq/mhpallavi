package com.example.dk.screens

import android.content.Context
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {

    val context = LocalContext.current

    val sharedPref =
        context.getSharedPreferences(
            "secure_pin",
            Context.MODE_PRIVATE
        )

    var pin by remember {
        mutableStateOf("")
    }

    var showResetDialog by remember {
        mutableStateOf(false)
    }

    var newPin by remember {
        mutableStateOf("")
    }

    val savedPin =
        sharedPref.getString(
            "user_pin",
            "1234"
        ) ?: "1234"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE7F5E8))
            .padding(24.dp),

        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(28.dp),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            ),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 24.dp,
                        vertical = 32.dp
                    ),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Icon(
                    imageVector = Icons.Default.Lock,

                    contentDescription = null,

                    tint = Color(0xFF2E7D32),

                    modifier = Modifier.size(80.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Devara Kaadu",

                    fontSize = 32.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF1B4332)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Sacred Grove Sentinel",

                    fontSize = 17.sp,

                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(36.dp))

                OutlinedTextField(

                    value = pin,

                    onValueChange = {

                        if (it.length <= 4) {
                            pin = it
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),

                    placeholder = {
                        Text("Enter 4 Digit PIN")
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(18.dp),

                    visualTransformation =
                        PasswordVisualTransformation(),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =
                            Color(0xFF2E7D32),

                        unfocusedBorderColor =
                            Color(0xFF9DB79E),

                        focusedContainerColor =
                            Color.White,

                        unfocusedContainerColor =
                            Color.White
                    )
                )

                Spacer(modifier = Modifier.height(28.dp))

                Button(

                    onClick = {

                        if (pin == savedPin) {

                            navController.navigate("home")
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    )
                ) {

                    Text(
                        text = "Login",

                        fontSize = 18.sp,

                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedButton(

                    onClick = {

                        showBiometricPrompt(
                            context = context,

                            onSuccess = {

                                navController.navigate("home")
                            }
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    shape = RoundedCornerShape(18.dp),

                    border = BorderStroke(
                        1.5.dp,
                        Color(0xFF2E7D32)
                    ),

                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF2E7D32)
                    )
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Text(
                            text = "🔐",

                            fontSize = 20.sp
                        )

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Text(
                            text =
                                "Login with Fingerprint",

                            fontSize = 17.sp,

                            fontWeight =
                                FontWeight.SemiBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                TextButton(
                    onClick = {
                        showResetDialog = true
                    }
                ) {

                    Text(
                        text = "Reset PIN",

                        fontSize = 17.sp,

                        fontWeight = FontWeight.SemiBold,

                        color = Color(0xFF2E7D32)
                    )
                }
            }
        }
    }

    if (showResetDialog) {

        AlertDialog(

            onDismissRequest = {
                showResetDialog = false
            },

            shape = RoundedCornerShape(22.dp),

            containerColor = Color.White,

            title = {

                Text(
                    text = "Reset PIN",

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF1B4332)
                )
            },

            text = {

                Column {

                    Text(
                        text = "Enter a new 4 digit PIN",

                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(

                        value = newPin,

                        onValueChange = {

                            if (it.length <= 4) {
                                newPin = it
                            }
                        },

                        modifier = Modifier.fillMaxWidth(),

                        singleLine = true,

                        shape = RoundedCornerShape(16.dp),

                        visualTransformation =
                            PasswordVisualTransformation(),

                        placeholder = {
                            Text("New PIN")
                        }
                    )
                }
            },

            confirmButton = {

                Button(

                    onClick = {

                        if (newPin.length == 4) {

                            sharedPref.edit()
                                .putString(
                                    "user_pin",
                                    newPin
                                )
                                .apply()

                            newPin = ""

                            showResetDialog = false
                        }
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    ),

                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Save")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showResetDialog = false
                    }
                ) {

                    Text(
                        text = "Cancel",

                        color = Color.Gray
                    )
                }
            }
        )
    }
}

fun showBiometricPrompt(
    context: Context,
    onSuccess: () -> Unit
) {

    val biometricManager =
        BiometricManager.from(context)

    if (
        biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG
        ) == BiometricManager.BIOMETRIC_SUCCESS
    ) {

        val executor =
            ContextCompat.getMainExecutor(context)

        val biometricPrompt = BiometricPrompt(

            context as FragmentActivity,

            executor,

            object : BiometricPrompt.AuthenticationCallback() {

                override fun onAuthenticationSucceeded(
                    result: BiometricPrompt.AuthenticationResult
                ) {

                    super.onAuthenticationSucceeded(result)

                    onSuccess()
                }
            }
        )

        val promptInfo = BiometricPrompt.PromptInfo.Builder()

            .setTitle("Fingerprint Login")

            .setSubtitle(
                "Authenticate to continue"
            )

            .setNegativeButtonText("Cancel")

            .build()

        biometricPrompt.authenticate(promptInfo)
    }
}