package com.surajkamble.stackedui

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.surajkamble.stackedui.ui.composable.StackedMovieCarousel
import com.surajkamble.stackedui.ui.model.Movie
import com.surajkamble.stackedui.ui.theme.StackedUiTheme

val sampleMovies = listOf(
    Movie(
        id = 1,
        title = "Spider-Man: Homecoming",
        duration = "2h 13m",
        posterUrl = "https://m.media-amazon.com/images/M/MV5BNDYxNjQyMjAtNTdiOS00NGYwLWFmNTAtNThmYjU5ZGI2YTI1XkEyXkFqcGdeQXVyMTMxODk2OTU@._V1_FMjpg_UX1000_.jpg"
    ),
    Movie(
        id = 2,
        title = "The Batman",
        duration = "2h 56m",
        posterUrl = "https://m.media-amazon.com/images/M/MV5BMDdmMTBiNTYtMDIzNi00NGVlLWIzMDYtZTk3MTQ3NGQxZGEwXkEyXkFqcGdeQXVyMzMwOTU5MDk@._V1_FMjpg_UX1000_.jpg"
    ),
    Movie(
        id = 3,
        title = "Dune: Part Two",
        duration = "2h 46m",
        posterUrl = "https://m.media-amazon.com/images/M/MV5BNzA1Njg4NzYxOV5BMl5BanBnXkFtZTgwODk5NjU3MzI@._V1_FMjpg_UX1000_.jpg"
    ),
    Movie(

        id = 4,
        title = "Interstellar",
        duration = "2h 49m",
        posterUrl = "https://m.media-amazon.com/images/M/MV5BZjdkOTU3MDktN2IxOS00OGEyLWFmMjktY2FiMmZkNWIyODZiXkEyXkFqcGdeQXVyMTMxODk2OTU@._V1_FMjpg_UX1000_.jpg"
    ),
    Movie(
        id = 5,
        title = "Blade Runner 2049",
        duration = "2h 44m",
        posterUrl = "https://m.media-amazon.com/images/M/MV5BNzA1Njg4NzYxOV5BMl5BanBnXkFtZTgwODk5NjU3MzI@._V1_FMjpg_UX1000_.jpg"
    )
)

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StackedUiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    StackedMovieCarousel(sampleMovies)
                }
            }
        }
    }
}