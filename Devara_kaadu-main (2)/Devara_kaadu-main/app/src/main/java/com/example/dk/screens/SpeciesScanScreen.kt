package com.example.dk.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@Composable
fun SpeciesScanScreen(speciesName: String = "") {

    var selectedImage by remember {
        mutableStateOf<Uri?>(null)
    }

    var plantName by remember {
        mutableStateOf("")
    }

    var scientificName by remember {
        mutableStateOf("")
    }

    var uses by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    var sacredInfo by remember {
        mutableStateOf("")
    }

    var scanCount by remember {
        mutableStateOf(0)
    }

    val imagePicker =
        rememberLauncherForActivityResult(
            contract =
                ActivityResultContracts.GetContent()
        ) { uri ->

            selectedImage = uri

            if (uri != null) {

                scanCount++

                when (scanCount) {

                    1 -> {

                        plantName = "Neem Tree"

                        scientificName =
                            "Azadirachta indica"

                        uses =
                            "Used in medicine, immunity improvement, skincare, and natural pest control."

                        location =
                            "Kathalekan Sacred Grove, Uttara Kannada"

                        sacredInfo =
                            "Villagers believe Neem trees protect sacred groves from harmful energies."
                    }

                    2 -> {

                        plantName =
                            "Drosera Indica"

                        scientificName =
                            "Drosera indica"

                        uses =
                            "Rare carnivorous medicinal plant found in wetland ecosystems."

                        location =
                            "Agumbe Rainforest Grove, Shivamogga"

                        sacredInfo =
                            "Locals associate this rare plant with monsoon forest spirits."
                    }

                    3 -> {

                        plantName =
                            "Wild Medicinal Herb"

                        scientificName =
                            "Rauvolfia serpentina"

                        uses =
                            "Traditionally used for blood pressure regulation and healing."

                        location =
                            "Kodagu Sacred Forest Region"

                        sacredInfo =
                            "Used in traditional healing rituals by forest communities."
                    }

                    4 -> {

                        plantName =
                            "Sacred Forest Flower"

                        scientificName =
                            "Melastoma malabathricum"

                        uses =
                            "Used in herbal medicine and soil restoration."

                        location =
                            "Brahmagiri Kaadu, Kodagu"

                        sacredInfo =
                            "Believed to bloom during sacred seasonal festivals."
                    }

                    else -> {

                        plantName =
                            "Ancient Forest Vine"

                        scientificName =
                            "Vanilla planifolia"

                        uses =
                            "Rare aromatic forest vine with medicinal and ecological value."

                        location =
                            "Western Ghats Sacred Canopy Zone"

                        sacredInfo =
                            "Protected inside sacred groves due to spiritual importance."
                    }
                }
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(20.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = "Species Scanner",

            fontSize = 30.sp,

            fontWeight = FontWeight.Bold,

            color = Color(0xFF1B4332)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Upload a plant image to identify it",

            fontSize = 16.sp,

            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(28.dp))

        Button(

            onClick = {

                imagePicker.launch("image/*")
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E7D32)
            ),

            shape = RoundedCornerShape(18.dp)
        ) {

            Text(
                text = "Upload Plant Image",

                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        selectedImage?.let {

            Image(
                painter =
                    rememberAsyncImagePainter(it),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(
                        RoundedCornerShape(20.dp)
                    ),

                contentScale =
                    ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (plantName.isNotEmpty()) {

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
                        text = "Species Identified",

                        fontWeight = FontWeight.Bold,

                        fontSize = 22.sp,

                        color = Color(0xFF1B4332)
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Text(
                        text =
                            "Plant Name: $plantName",

                        fontSize = 17.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "Scientific Name: $scientificName",

                        fontSize = 17.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "Uses: $uses",

                        fontSize = 17.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "Sacred Grove Location: $location",

                        fontSize = 17.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "Traditional Knowledge: $sacredInfo",

                        fontSize = 17.sp
                    )

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Text(
                        text =
                            "History Unlocked",

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF2E7D32),

                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}
