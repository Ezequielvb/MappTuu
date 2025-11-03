package com.example.mapptuu.di

import com.example.mapptuu.data.repository.ActivityInMemoryRepository
import com.example.mapptuu.data.repository.ActivityRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    // @Binds indica a Hilt que para inyectar la interfaz ActivityRepository,
    // debe usar la clase ActivityInMemoryRepository como su implementación.
    // Es más eficiente que @Provides porque no necesita crear métodos instanciadores, solo vincula una clase ya creada por @Inject constructor.
    // El metodo es abstracto porque le indica a Hilt la vinculación, pero no necesita lógica interna.
    // @Singleton asegura que la instancia de PokemonInMemoryRepository será única en toda la app.
    @Binds
    @Singleton
    abstract fun bindActivityRepository(repository: ActivityInMemoryRepository): ActivityRepository
}