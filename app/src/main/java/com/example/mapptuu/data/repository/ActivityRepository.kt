package com.example.mapptuu.data.repository

import com.example.mapptuu.data.model.Activity
import kotlinx.coroutines.flow.Flow


interface ActivityRepository {
    fun getAllActivities(): Flow<List<Activity>>

    fun getActivityID(id: Long): Flow<Activity?>

    fun addActivity(activity: Activity)

    fun getLastId(): Long
}