package com.example.examen_interfaces

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                PerfilScreen()
            }
        }
    }
}

@Composable
fun PerfilScreen() {

    var contador by rememberSaveable { mutableStateOf(0) }

    // Solo 2 elementos
    val lista = listOf("Modo bienestar 1", "Modo bienestar 2", "Modo bienestar 3")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFB077B5))
            .padding(16.dp)
    ) {

        // DATOS DEL ALUMNO
        item {
            Column {
                Text(
                    text = "Felipe",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Lotas Bienestar",
                    fontSize = 30.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // IMAGEN + CONTADOR
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.like),
                    contentDescription = "Imagen interactiva",
                    modifier = Modifier
                        .size(200.dp) // MÁS GRANDE
                        .clickable {
                            contador++
                        }
                )

                Spacer(modifier = Modifier.width(20.dp))

                Text(
                    text = "Modo bienestar: $contador",
                    fontSize = 24.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }


        // LISTA VERTICAL
        items(lista) { elemento ->

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.like),
                        contentDescription = elemento,
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = elemento,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // LISTA HORIZONTAL
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(6) {
                        Image(
                            painter = painterResource(id = R.drawable.like),
                            contentDescription = "Imagen horizontal",
                            modifier = Modifier
                                .size(120.dp), // Tamaño uniforme
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}
