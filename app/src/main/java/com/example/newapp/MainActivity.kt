package com.example.newapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newapp.ui.theme.NewAppTheme

// Modelo de datos
data class News(val title: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewAppTheme {
                NoticiasScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoticiasScreen() {
    val latestNews = listOf(
        News("El presidente de EE.UU. no muestra signos de arrepentimiento..."),
        News("Bañarse en la piscina del desierto de Cleopatra"),
        News("Gigantes tecnológicos")
    )

    val worldNews = listOf(
        News("El presidente de EE.UU. no muestra signos de arrepentimiento..."),
        News("Bañarse en la piscina del desierto de Cleopatra"),
        News("Gigantes tecnológicos"),
        News("El rover de Marte envía")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = "Buscar")
                        },
                        placeholder = { Text("Buscar") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text("Noticias", fontWeight = FontWeight.Bold, color = Color.Black)
                Text("Eventos", color = Color.Gray)
                Text("Clima", color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Últimas noticias
            Text("Últimas noticias", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            LazyRow {
                items(latestNews) { news ->
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(200.dp, 120.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF7E57C2))
                            .padding(24.dp)
                            .padding(end = 8.dp)
                    ) {
                        Text(news.title, color = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Alrededor del mundo
            Text("Alrededor del mundo", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxHeight(),
                content = {
                    items(worldNews) { news ->
                        Box(
                            modifier = Modifier
                                .padding(8.dp)
                                .height(150.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.LightGray),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Text(
                                text = news.title,
                                modifier = Modifier.padding(8.dp),
                                color = Color.Black
                            )
                        }
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NoticiasPreview() {
    NewAppTheme {
        NoticiasScreen()
    }
}
