package com.example.dk.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MythLegendScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Myth & Legend",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFF1B4332)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text =
                "Exploring the connection between sacred beliefs and ecological science.",

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(

            shape = RoundedCornerShape(22.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Traditional Belief",

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF2E7D32)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text =
                        "Villagers believe the sacred grove is protected by the forest deity known as 'Vanadevata'. Cutting trees or disturbing the grove is believed to bring misfortune to the village.",

                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text =
                        "During annual rituals, local communities offer prayers to protect rainfall, fertility, and forest life.",

                    fontSize = 17.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(

            shape = RoundedCornerShape(22.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Scientific Fact",

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF1565C0)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text =
                        "Sacred groves act as biodiversity hotspots that preserve endangered plant species, medicinal herbs, pollinators, and water recharge systems.",

                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text =
                        "Researchers have found that sacred groves help maintain local climate balance, reduce soil erosion, and protect groundwater levels.",

                    fontSize = 17.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(

            shape = RoundedCornerShape(22.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Cultural Importance",

                    fontSize = 24.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF6A1B9A)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text =
                        "Sacred groves preserve traditional ecological knowledge passed through generations. These forests are living examples of how culture and conservation can coexist.",

                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text =
                        "In Karnataka, sacred groves such as Kaavu and Bana continue to protect rare endemic species through community faith and collective responsibility.",

                    fontSize = 17.sp
                )
            }
        }
    }
}