package com.example.android109_jetpackcompose.presentation.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.presentation.ui.theme.Background
import com.example.android109_jetpackcompose.presentation.ui.theme.LightGray
import com.example.android109_jetpackcompose.presentation.ui.theme.Orange
import com.example.android109_jetpackcompose.presentation.viewmodel.MovieDetailsViewModel
import com.example.android109_jetpackcompose.presentation.viewmodel.SavedViewModel


@Composable
fun MovieDetailsScreen(
    movieId: Int,
    viewModel: MovieDetailsViewModel = viewModel()
) {
    val context = LocalContext.current
    val trailerKey by viewModel.trailerKey.collectAsState()
    val savedViewModel: SavedViewModel = viewModel()
    val isSaved by savedViewModel.isSaved.collectAsState()
    val movie by viewModel.movie.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.getMovie(movieId)
        viewModel.getTrailer(movieId)
        savedViewModel.checkMovie(movieId)
    }
    movie?.let {
        MovieDetailsContent(
            movie = it,
            isSaved = isSaved,
            onSaveClick = {
                savedViewModel.toggle(it)
            },
            onPlayClick = {
                if (trailerKey.isNotEmpty()) {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.youtube.com/watch?v=$trailerKey")
                    )
                    context.startActivity(intent)
                }
            },
            onShareClick = {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        """
                              ${it.title} 
                              Rating: ${String.format("%.1f", it.voteAverage)}
                              https://www.themoviedb.org/movie/${it.id}
                         """.trimIndent()
                    )
                }
                context.startActivity(
                    Intent.createChooser(
                        shareIntent,
                        "Share movie"
                    )
                )
            }
        )
    }

}

@Composable
fun MovieDetailsContent(
    movie: MovieDetailsModel,
    isSaved: Boolean,
    onSaveClick: () -> Unit = {},
    onPlayClick: () -> Unit = {},
    onShareClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        PosterSection(
            movie = movie,
            isSaved = isSaved,
            onSaveClick = onSaveClick
        )
        InfoSection(
            movie,
            onPlayClick = onPlayClick,
            onShareClick = onShareClick
        )
    }
}

@Composable
fun PosterSection(
    movie: MovieDetailsModel,
    isSaved: Boolean,
    onSaveClick: () -> Unit = {}){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ){
        AsyncImage(
            model =
                "https://image.tmdb.org/t/p/w780${movie.backdropPath}",
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        IconButton(
            onClick = onSaveClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector =
                    if (isSaved)
                        Icons.Default.Bookmark
                    else
                        Icons.Default.BookmarkBorder,
                contentDescription = null,
                tint = Color.White
            )
        }
    }
}

@Composable
fun InfoSection(
    movie: MovieDetailsModel,
    onPlayClick: () -> Unit = {},
    onShareClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Text(
            text = movie.title,
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically

        ) {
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
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(14.dp))
            Icon(
                imageVector = Icons.Default.AccessTime,
                contentDescription = null,
                tint = LightGray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${movie.runtime} min",
                color = LightGray,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = movie.releaseDate.take(4),
                color = LightGray,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(22.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onPlayClick,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Orange
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = Color.Black
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "Play Now",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            IconButton(
                onClick = onShareClick,
                modifier = Modifier
                    .size(56.dp)
                    .background(
                        Color(0xFF1C1B27),
                        RoundedCornerShape(16.dp)
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = movie.overview,
            color = LightGray,
            lineHeight = 24.sp,
            fontSize = 15.sp
        )
        Spacer(modifier = Modifier.height(28.dp))

    }
}