
package com.example.mapptuu.navegation

import kotlinx.serialization.Serializable

@Serializable
sealed class Destination(val route: String){

    @Serializable
    object ListScreen: Destination(route = "MappTuuListScreen")
    @Serializable
    data class Detail(val id: Long): Destination(route = "MappTuuDetailViewModel/{$id}")
    @Serializable
    object CreateScreen: Destination(route = "MappTuuCreateScreen")
}