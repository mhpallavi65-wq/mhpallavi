package com.example.dk.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AiAssistantScreen() {

    var userQuestion by remember {
        mutableStateOf("")
    }

    val chatList = remember {
        mutableStateListOf<Pair<String, String>>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(20.dp)
    ) {

        Text(
            text = "AI Eco Assistant",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFF1B4332)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text =
                "Ask questions about sacred groves and biodiversity",

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(

            value = userQuestion,

            onValueChange = {
                userQuestion = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Ask AI Assistant")
            },

            shape = RoundedCornerShape(18.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                if (userQuestion.isNotEmpty()) {

                    val answer = when {

                        userQuestion.contains(
                            "Neem",
                            true
                        ) -> {

                            "Neem Tree is widely used in traditional medicine, skincare, immunity improvement and pest control."
                        }

                        userQuestion.contains(
                            "Sacred grove",
                            true
                        ) -> {

                            "Sacred groves protect biodiversity and preserve traditional ecological knowledge."
                        }

                        userQuestion.contains(
                            "Biodiversity",
                            true
                        ) -> {

                            "Biodiversity helps maintain ecological balance and climate resilience."
                        }

                        userQuestion.contains(
                            "Drosera",
                            true
                        ) -> {

                            "Drosera is a rare carnivorous medicinal plant found in wetland ecosystems."
                        }

                        userQuestion.contains(
                            "Climate",
                            true
                        ) -> {

                            "Sacred groves act as micro-climate coolers and water recharge systems."
                        }

                        userQuestion.contains(
                            "Conservation",
                            true
                        ) -> {

                            "Forest conservation helps preserve endangered species and natural habitats."
                        }

                        else -> {

                            "Devara-Kaadu protects sacred forests, biodiversity and traditional ecological heritage."
                        }
                    }

                    chatList.add(
                        Pair(userQuestion, answer)
                    )

                    userQuestion = ""
                }
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32)
            ),

            shape = RoundedCornerShape(18.dp),

            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Ask AI",

                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement =
                Arrangement.spacedBy(14.dp)
        ) {

            items(chatList) { chat ->

                Card(

                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Text(
                            text =
                                "You: ${chat.first}",

                            fontWeight =
                                FontWeight.Bold,

                            color = Color(0xFF1B4332)
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Text(
                            text =
                                "AI: ${chat.second}",

                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}