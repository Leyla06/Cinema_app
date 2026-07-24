package com.example.android109_jetpackcompose.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.android109_jetpackcompose.R
import com.example.android109_jetpackcompose.model.MovieModel
import com.example.android109_jetpackcompose.ui.theme.Background
import com.example.android109_jetpackcompose.ui.theme.Brown
import com.example.android109_jetpackcompose.ui.theme.LightGray
import com.example.android109_jetpackcompose.ui.theme.LightGray2
import com.example.android109_jetpackcompose.ui.theme.Orange
import com.example.android109_jetpackcompose.viewmodel.HomeViewModel
import java.util.Calendar
import androidx.compose.foundation.lazy.items
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(viewModel: HomeViewModel = viewModel(),navController: NavController){
    val trendingMovies by viewModel.trendingMovies.collectAsState()
    val recommendedMovie by viewModel.recommendedMovies.collectAsState()
    val genres by viewModel.genres.collectAsState()
    val currentUser = FirebaseAuth.getInstance().currentUser
    val userName = currentUser?.email ?: "User"
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ){
        item {
            HeaderSection(userName = userName)
            Spacer(modifier = Modifier.height(8.dp))
        }
        item {
            recommendedMovie?.let { movie ->
                RecommendedMovieCard(
                    movie = movie,
                    genreNames = viewModel.getGenreNames(movie.genreIds),
                    onPlayClick = {},
                    onInfoClick = {}
                )
            }
        }
        item {
            Spacer(modifier = Modifier.height(16.dp))
            MovieSection(
                title = "Trending Now",
                movies = trendingMovies,
                onMovieClick = { movie ->
                    navController.navigate("details/${movie.id}")
                }
            )
        }
    }
}

@Composable
fun HeaderSection(userName: String){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Column{
            Text(
                text = getGreeting(),
                color = LightGray,
                fontSize = 12.sp,
                letterSpacing = 1.sp
            )
            Text(
                text = userName,
                color = Color.White,
                fontSize = 16.sp,
                letterSpacing = 1.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(androidx.compose.foundation.shape.CircleShape)
                .background(Brown)
                .border(
                    width = 1.dp,
                    color = Orange,
                    shape = androidx.compose.foundation.shape.CircleShape
                ),
            contentAlignment = Alignment.Center
        ){
            Text(
                text = userName.firstOrNull()?.uppercaseChar()?.toString() ?: "U",
                color = Orange,
                fontSize = 16.sp,
                letterSpacing = 1.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
    }
}
fun getGreeting(): String{
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when(hour){
        in 5..11 -> "GOOD MORNING"
        in 12..16 -> "GOOD AFTERNOON"
        in 17..20 -> "GOOD EVENING"
        else -> "GOOD NIGHT"
    }
}

@Composable
fun RecommendedMovieCard(
    movie: MovieModel,
    genreNames: List<String>,
    onPlayClick: () -> Unit,
    onInfoClick: () -> Unit
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .padding(horizontal = 20.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box {
            AsyncImage(
                model =  "https://image.tmdb.org/t/p/w780${movie.backdropPath}",
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.3f))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                genreNames.take(3).forEach { genre ->
                    GenreChip(genre = genre)
                }
            }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = movie.title,
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onPlayClick,
                        modifier = Modifier
                            .height(32.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Orange, contentColor = Color.Black)
                    ){
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Play",
                            fontSize = 14.sp
                        )
                    }
                    OutlinedButton(
                        onClick = onInfoClick,
                        modifier = Modifier
                            .height(32.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color.LightGray.copy(0.35f), contentColor = Color.White)
                    ){
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Info",
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Orange,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = String.format("%.1f", movie.voteAverage),
                            color = Orange,
                            fontSize = 14.sp,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                    }
                }
            }
        }

    }
}

@Composable
fun GenreChip(genre: String) {
    Surface(
        modifier = Modifier.border(
            width = 1.dp,
            color = Color.LightGray.copy(0.2f),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
        ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
        color = Color.Black.copy(0.1f)
    ){
        Text(
            text = genre,
            color = LightGray2,
            fontSize = 8.sp,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun MovieCard(
    movie: MovieModel,
    modifier: Modifier = Modifier,
    onMovieClick: () -> Unit
){
    Card(
        modifier = Modifier
            .clickable { onMovieClick() },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box{
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",
                contentDescription = movie.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 4.dp),
                    text = movie.title,
                    color = Color.White,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                    maxLines = 1
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Orange,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = movie.voteAverage.toString(),
                        color = Orange,
                        fontSize = 10.sp,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                }
            }

        }
    }
}

@Composable
fun MovieSection(
    title: String,
    movies: List<MovieModel>,
    onMovieClick: (MovieModel) -> Unit
){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
            Text(
                text = "See all >",
                color = Orange,
                fontSize = 12.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ){
            items(movies) { movie ->
                MovieCard(
                    movie = movie,
                    modifier = Modifier
                        .width(150.dp)
                        .height(220.dp),
                    onMovieClick = {
                        onMovieClick(movie)
                    }
                )
            }
        }
    }
}