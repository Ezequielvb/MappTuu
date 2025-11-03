package com.example.mapptuu.ui.list

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel // Import corregido
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mapptuu.data.model.Activity


@Composable
fun MappTuuListScreen(
    modifier: Modifier = Modifier,
    viewModel: MappTuuListViewModel = hiltViewModel(),
    onShowDetail: (Long) -> Unit
){
    // 1. uiState ahora puede ser Loading, Error, o Loaded
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 2. Usamos 'when' para reaccionar al estado actual
    when (val state = uiState) {

        // 3. Estado de Carga: Muestra un spinner
        is MappTuuListUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        // 4. Estado de Error: Muestra el mensaje
        is MappTuuListUiState.Error -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = state.message)
            }
        }

        // 5. Estado de Éxito: Muestra la lista
        is MappTuuListUiState.Loaded -> {

            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            ) {
                items(
                    // 6. Corregido: Itera sobre 'state.activities'
                    items = state.activities,
                    key = { item ->
                        item.id
                    }
                ){ item ->
                    ActivityListItemCard(
                        activityId = item.id,
                        name = item.name,
                        image = item.image,
                        onShowDetail = onShowDetail
                    )
                }
            }
        }
    }
}

@Composable
fun ActivityListItemCard(
    modifier: Modifier = Modifier,
    activityId: Long,
    name: String,
    image: Int,
    onShowDetail: (Long) -> Unit
){
    Card (
        modifier = modifier.fillMaxWidth().padding(8.dp).clickable(enabled = true, onClick = {
            onShowDetail(activityId)
        } )
    ){
        Row {
            Image(
                painterResource(image),
                contentDescription = "",
                Modifier.size(120.dp)
            )
            Text(text = name,
                style = MaterialTheme.typography.labelSmall)
        }
    }
}

