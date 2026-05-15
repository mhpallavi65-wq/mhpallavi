package com.example.dk.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(20.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = "Devara Kaadu",

                fontSize = 32.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF1B4332)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Sacred Grove Dashboard",

                fontSize = 18.sp,

                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(28.dp))

            Column(
                verticalArrangement =
                    Arrangement.spacedBy(18.dp)
            ) {

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(18.dp)
                ) {

                    HomeCard(

                        title = "Grove Directory",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Home,

                                contentDescription = null,

                                tint = Color(0xFF2E7D32),

                                modifier = Modifier.size(42.dp)
                            )
                        },

                        onClick = {
                            navController.navigate("directory")
                        },

                        modifier = Modifier.weight(1f)
                    )

                    HomeCard(

                        title = "Species Scan",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Lock,

                                contentDescription = null,

                                tint = Color(0xFF2E7D32),

                                modifier = Modifier.size(42.dp)
                            )
                        },

                        onClick = {
                            navController.navigate("scan")
                        },

                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(18.dp)
                ) {

                    HomeCard(

                        title = "Myth & Legend",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Info,

                                contentDescription = null,

                                tint = Color(0xFF2E7D32),

                                modifier = Modifier.size(42.dp)
                            )
                        },

                        onClick = {
                            navController.navigate("myth")
                        },

                        modifier = Modifier.weight(1f)
                    )

                    HomeCard(

                        title = "Conservation Alert",

                        icon = {
                            Icon(
                                imageVector =
                                    Icons.Default.Warning,

                                contentDescription = null,

                                tint = Color(0xFF2E7D32),

                                modifier = Modifier.size(42.dp)
                            )
                        },

                        onClick = {
                            navController.navigate("alert")
                        },

                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                HomeCard(

                    title = "AI Assistant",

                    icon = {
                        Icon(
                            imageVector =
                                Icons.Default.Info,

                            contentDescription = null,

                            tint = Color(0xFF2E7D32),

                            modifier = Modifier.size(42.dp)
                        )
                    },

                    onClick = {
                        navController.navigate("ai")
                    },

                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val interactionSource =
        remember { MutableInteractionSource() }

    val isPressed by interactionSource
        .collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.05f else 1f,
        label = ""
    )

    Card(

        modifier = modifier
            .height(170.dp)
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {
                onClick()
            },

        shape = RoundedCornerShape(24.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),

            verticalArrangement =
                Arrangement.Center,

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            icon()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = title,

                fontSize = 17.sp,

                fontWeight = FontWeight.SemiBold,

                color = Color(0xFF1B4332)
            )
        }
    }
}