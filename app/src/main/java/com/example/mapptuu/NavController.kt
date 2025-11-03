package com.example.mapptuu

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mapptuu.navegation.Destination
import com.example.mapptuu.ui.create.MappTuuCreateScreen  // AÑADIR este import
import com.example.mapptuu.ui.detail.MappTuuDetailScreen
import com.example.mapptuu.ui.list.MappTuuListScreen


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavController(){
    val navController = rememberNavController()
    Scaffold(
        topBar =
            {
                TopAppBar(
                    title = { Text(text = "MappTuu") },
                    actions = {
                        IconButton(onClick = { navController.navigate(Destination.CreateScreen) }) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Crear actividad"
                            )
                        }
                    }
                )
            }
    ) {innerPadding ->
        val contentModifier = Modifier.consumeWindowInsets(innerPadding).padding(innerPadding)

        NavHost(
            modifier = contentModifier,
            navController = navController,
            startDestination = Destination.ListScreen
        ){
            composable <Destination.ListScreen>{
                MappTuuListScreen(
                    modifier = Modifier,
                    onShowDetail = {id -> navController.navigate(Destination.Detail(id))}
                )
            }
            composable <Destination.Detail>{
                MappTuuDetailScreen(
                )
            }
            composable <Destination.CreateScreen>{  // AÑADIR esta ruta
                MappTuuCreateScreen(
                    onActivityCreated = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}