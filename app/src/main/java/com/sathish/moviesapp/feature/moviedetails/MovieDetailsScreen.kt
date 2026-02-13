package com.sathish.moviesapp.feature.moviedetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.sathish.moviesapp.R
import com.sathish.moviesapp.helper.ImageUrlBuilder
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailsScreen(
    viewModel: MovieDetailsVM,
    onBack:() -> Unit
) {

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.str_detailScreen),
                        style = TextStyle(
                            fontSize = 25.sp,
                            fontFamily = FontFamily(Font(R.font.sf_pro)),
                            fontWeight = FontWeight.W400,
                            color = Color.Black
                        ),
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        onBack()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                        )
                    }
                }
            )
        },
        content = { scaffoldPadding ->
            MovieDetailsContent(
                viewModel,
                scaffoldPadding
            )
        }
    )
}

@Composable
fun MovieDetailsContent(viewModel: MovieDetailsVM, scaffoldPadding: PaddingValues) {
   val state by viewModel.uiState.collectAsStateWithLifecycle()

   when {
       state.isLoading -> {
           Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
               CircularProgressIndicator()
           }
       }
       state.error != null -> {
           Box(
               modifier = Modifier.fillMaxSize(),
               contentAlignment = Alignment.Center
           ) {
               Column(horizontalAlignment = Alignment.CenterHorizontally) {
                   Text(stringResource(R.string.str_error_no_internet))
               }
           }
       }
       state.movie != null -> {
           val movie = state.movie!!
           LazyColumn(
               modifier = Modifier.fillMaxSize(),
               contentPadding = PaddingValues(
                   start = scaffoldPadding.calculateStartPadding(LocalLayoutDirection.current) + 8.dp,
               end = scaffoldPadding.calculateEndPadding(LocalLayoutDirection.current) + 8.dp,
               top = scaffoldPadding.calculateTopPadding(),
               bottom = scaffoldPadding.calculateBottomPadding()
           )
           ) {
               item {
                   AsyncImage(
                       model = ImageUrlBuilder.buildImageUrl(movie.posterPath, "w400"),
                       contentDescription = null,
                       modifier = Modifier
                           .fillMaxWidth()
                           .height(400.dp),
                       contentScale = ContentScale.Fit
                   )

                   Spacer(Modifier.height(16.dp))

                   Text(movie.title, style = MaterialTheme.typography.headlineSmall)

                   Spacer(Modifier.height(8.dp))

                   Text("⭐ ${String.format(Locale.US,"%.1f", movie.rating)}")

                   Spacer(Modifier.height(8.dp))

                   Text(stringResource(R.string.str_release, movie.releaseDate))

                   Spacer(Modifier.height(16.dp))

                   Text(movie.overview)
               }
           }
       }
   }
}