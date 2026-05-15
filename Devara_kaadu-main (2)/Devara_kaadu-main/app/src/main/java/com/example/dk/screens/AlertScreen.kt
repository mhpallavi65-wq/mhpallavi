package com.example.dk.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AlertScreen() {

    var issueText by remember {
        mutableStateOf("")
    }

    var editingIndex by remember {
        mutableStateOf(-1)
    }

    val reports = remember {
        mutableStateListOf<String>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(20.dp)
    ) {

        Text(
            text = "Conservation Alert",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFF1B4332)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text =
                "Report illegal activities or environmental issues",

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(

            value = issueText,

            onValueChange = {
                issueText = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Enter Issue")
            },

            shape = RoundedCornerShape(18.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Button(

            onClick = {

                if (issueText.isNotEmpty()) {

                    if (editingIndex >= 0) {

                        reports[editingIndex] =
                            issueText

                        editingIndex = -1

                    } else {

                        reports.add(issueText)
                    }

                    issueText = ""
                }
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32)
            ),

            shape = RoundedCornerShape(18.dp),

            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text =
                    if (editingIndex >= 0)
                        "Update Report"
                    else
                        "Submit Report",

                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Recent Reports",

            fontWeight = FontWeight.Bold,

            fontSize = 24.sp,

            color = Color(0xFF1B4332)
        )

        Spacer(modifier = Modifier.height(18.dp))

        LazyColumn(
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            itemsIndexed(reports) { index, report ->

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
                            text = report,

                            fontSize = 17.sp
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Row(

                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {

                            Button(

                                onClick = {

                                    issueText = report

                                    editingIndex =
                                        index
                                },

                                colors =
                                    ButtonDefaults
                                        .buttonColors(
                                            containerColor =
                                                Color(
                                                    0xFF388E3C
                                                )
                                        )
                            ) {

                                Text("Edit")
                            }

                            Button(

                                onClick = {

                                    reports.removeAt(index)

                                    if (
                                        editingIndex ==
                                        index
                                    ) {

                                        issueText = ""

                                        editingIndex = -1
                                    }
                                },

                                colors =
                                    ButtonDefaults
                                        .buttonColors(
                                            containerColor =
                                                Color(
                                                    0xFFD32F2F
                                                )
                                        )
                            ) {

                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}