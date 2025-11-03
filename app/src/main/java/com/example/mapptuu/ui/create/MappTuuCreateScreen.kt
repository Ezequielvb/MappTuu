package com.example.mapptuu.ui.create

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mapptuu.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MappTuuCreateScreen(
    modifier: Modifier = Modifier,
    viewModel: MappTuuCreateViewModel = hiltViewModel(),
    onActivityCreated: () -> Unit = {}
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var nameText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var selectedImageIndex by remember { mutableIntStateOf(0) }

    // Lista de imágenes disponibles
    val availableImages = listOf(
        R.drawable.catamaran,
        R.drawable.pompidou,
        R.drawable.castillogibralfaro
    )
    val imageNames = listOf("Catamaran", "Pompidou", "Castillo Gibralfaro")

    // Manejar el estado de éxito
    when (val state = uiState) {
        is MappTuuCreateUiState.Success -> {
            // Cuando se crea exitosamente, navegar de vuelta
            onActivityCreated()
            viewModel.resetState()
        }
        else -> {}
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Crear Nueva Actividad",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Campo de nombre
        OutlinedTextField(
            value = nameText,
            onValueChange = { nameText = it },
            label = { Text("Nombre de la actividad") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = uiState !is MappTuuCreateUiState.Saving
        )

        // Selector de imagen
        Image(
            painter = painterResource(R.drawable.castillogibralfaro),
            contentDescription = "Hola",
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(200.dp)
        )
        /*ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = imageNames[selectedImageIndex],
                onValueChange = {},
                readOnly = true,
                label = { Text("Imagen") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                enabled = uiState !is MappTuuCreateUiState.Saving
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                imageNames.forEachIndexed { index, imageName ->
                    DropdownMenuItem(
                        text = { Text(imageName) },
                        onClick = {
                            selectedImageIndex = index
                            expanded = false
                        }
                    )
                }
            }
        }*/

        Spacer(modifier = Modifier.height(8.dp))

        // Mensaje de error
        if (uiState is MappTuuCreateUiState.Error) {
            Text(
                text = (uiState as MappTuuCreateUiState.Error).message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Botón de guardar
        Button(
            onClick = {
                viewModel.createActivity(nameText, availableImages[selectedImageIndex])
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = nameText.isNotBlank() && uiState !is MappTuuCreateUiState.Saving
        ) {
            when (uiState) {
                is MappTuuCreateUiState.Saving -> {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .width(16.dp)
                                .height(16.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Guardando...")
                    }
                }
                else -> {
                    Text("Crear Actividad")
                }
            }
        }
    }
}