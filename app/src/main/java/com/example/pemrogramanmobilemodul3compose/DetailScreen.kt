package com.example.pemrogramanmobilemodul3compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DetailScreen(gameId: Int, navController: NavController) {
    val game = DataSource.getGames().find { it.id == gameId } ?: return

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF1A1A2E)
    ) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = game.title,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = game.year.toString(),
                        color = Color(0xFFAAAAAA),
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text("Genre", color = Color(0xFFE94560), fontWeight = FontWeight.Bold)
                Text(game.genre, color = Color(0xFFCCCCCC))

                Spacer(modifier = Modifier.height(12.dp))
                Text("Platform", color = Color(0xFFE94560), fontWeight = FontWeight.Bold)
                Text(game.platform, color = Color(0xFFCCCCCC))

                Spacer(modifier = Modifier.height(12.dp))
                Text("Developer", color = Color(0xFFE94560), fontWeight = FontWeight.Bold)
                Text(game.developer, color = Color(0xFFCCCCCC))

                Spacer(modifier = Modifier.height(12.dp))
                Text("Description", color = Color(0xFFE94560), fontWeight = FontWeight.Bold)
                Text(
                    text = game.description,
                    color = Color(0xFFCCCCCC),
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { navController.navigateUp() }) {
                    Text("Back")
                }
            }
        }
    }
}