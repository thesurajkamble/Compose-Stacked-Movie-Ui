package com.surajkamble.stackedui.ui.composable

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.surajkamble.stackedui.ui.model.Movie
import com.surajkamble.stackedui.ui.modifier.stackedCarouselTransition
import kotlin.math.absoluteValue


@Composable
fun StackedMovieCarousel(
    movies: List<Movie>,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(pageCount = { movies.size })

    HorizontalPager(
        state = pagerState,
        modifier = modifier
            .fillMaxWidth()
            .height(450.dp),
        contentPadding = PaddingValues(horizontal = 48.dp)
    ) { page ->
        val pageOffset = (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
        val absPageOffset = pageOffset.absoluteValue
        val movie = movies[page]

        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 48.dp)
                .stackedCarouselTransition(pageOffset),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = if (absPageOffset < 0.5f) 8.dp else 2.dp
            )
        ) {
            MoviePosterContent(movie = movie)
        }
    }
}


