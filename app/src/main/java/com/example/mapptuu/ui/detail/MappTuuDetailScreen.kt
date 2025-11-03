package com.example.mapptuu.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mapptuu.R

@Composable
fun MappTuuDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: MappTuuDetailViewModel = hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Manejar los diferentes estados
    when (val state = uiState) {
        is MappTuuDetailUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is MappTuuDetailUiState.Error -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Error: ${state.message}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        is MappTuuDetailUiState.Loaded -> {
            MappTuuDetailContent(
                modifier = modifier,
                name = state.activity.name,
                image = state.activity.image
            )
        }
    }
}

@Composable
fun MappTuuDetailContent(
    modifier: Modifier = Modifier,
    name: String,
    image: Int
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = name,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(200.dp)
        )
        Text(name)

    }
}

@Preview
@Composable
fun MappTuuDetailScreenPreview(){
    Surface{
        MappTuuDetailContent(name = "Catamaran", image = R.drawable.catamaran)
    }
}