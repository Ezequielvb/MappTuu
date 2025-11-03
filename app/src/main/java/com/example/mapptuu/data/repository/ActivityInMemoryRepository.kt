package com.example.mapptuu.data.repository

import com.example.mapptuu.R
import com.example.mapptuu.data.model.Activity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ActivityInMemoryRepository @Inject constructor(): ActivityRepository {
    val activityList: MutableList<Activity> = mutableListOf(
        Activity(
            id = 1,
            name = "Catamaran",
            image = R.drawable.catamaran
        ),
        Activity(
            id = 2,
            name = "Museo PompiDou",
            image = R.drawable.pompidou
        ),
        Activity(
            id = 3,
            name = "Castillo Gibralfaro",
            image = R.drawable.castillogibralfaro
        ),
    )


    override fun getAllActivities(): Flow<List<Activity>> {
        return flow {
            emit(activityList)
        }
    }

    override fun getActivityID(id: Long): Flow<Activity?>{
        return flow {
            emit(activityList.find { it.id == id })
        }
    }
    override fun addActivity(activity: Activity) {
        activityList.add(activity)
    }

    override fun getLastId(): Long {
        return activityList.last().id
    }

}


