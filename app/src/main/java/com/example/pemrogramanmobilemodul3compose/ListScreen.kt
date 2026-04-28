package com.example.pemrogramanmobilemodul3compose

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable

val ColorBackground = Color(0xFF1A1A2E)
val ColorCard = Color(0xFF16213E)
val ColorTitle = Color(0xFFDCD4D4)
val ColorYear = Color(0xFF9362DE)
val ColorGenre = Color(0xFFA4A1A1)
val ColorDescription = Color(0xFF908D8D)

@Composable
fun ListScreen(navController: NavController) {
    val games = DataSource.getGames()
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val columns = if (isLandscape) 2 else 1

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ColorBackground
    ) {
        LazyColumn(
            contentPadding = PaddingValues(8.dp)
        ) {
            item {
                Text(
                    text = "Featured Games",
                    color = ColorTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(games.take(3)) { game ->
                        FeaturedGameItem(
                            game = game,
                            onClick = { navController.navigate("detail/${game.id}") }
                        )
                    }
                }
            }

            item {
                Text(
                    text = "All Games",
                    color = ColorTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
                )
            }

            if (isLandscape) {
                items(games.chunked(columns)) { rowGames ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowGames.forEach { game ->
                            Box(modifier = Modifier.weight(1f)) {
                                GameItem(
                                    game = game,
                                    onSiteClick = {
                                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(game.officialUrl))
                                        context.startActivity(intent)
                                    },
                                    onDetailClick = {
                                        navController.navigate("detail/${game.id}")
                                    }
                                )
                            }
                        }
                        if (rowGames.size < columns) {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(games) { game ->
                    GameItem(
                        game = game,
                        onSiteClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(game.officialUrl))
                            context.startActivity(intent)
                        },
                        onDetailClick = {
                            navController.navigate("detail/${game.id}")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FeaturedGameItem(game: Game, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .height(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ColorCard)
    ) {
        Column {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )
            Text(
                text = game.title,
                color = ColorTitle,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = game.year.toString(),
                color = ColorYear,
                fontSize = 11.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Composable
fun GameItem(game: Game, onSiteClick: () -> Unit, onDetailClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ColorCard)
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(90.dp)
                    .height(130.dp)
                    .clip(RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = game.title,
                        color = ColorTitle,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = game.year.toString(),
                        color = ColorYear,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = game.genre,
                        color = ColorGenre,
                        fontSize = 13.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = game.platform,
                        color = ColorGenre,
                        fontSize = 13.sp
                    )
                }

                Text(
                    text = game.description,
                    color = ColorDescription,
                    fontSize = 12.sp,
                    maxLines = 3,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = onSiteClick) {
                        Text("Site")
                    }
                    Spacer(modifier = Modifier.width(5.dp))
                    Button(onClick = onDetailClick) {
                        Text("Detail")
                    }
                }
            }
        }
    }
}