package com.example.travelcompanion.model.data

import androidx.lifecycle.LiveData
import com.example.travelcompanion.model.Trip
import com.example.travelcompanion.model.TripActivity
import com.example.travelcompanion.model.data.dao.TripDao
import com.example.travelcompanion.model.data.dao.ActivityDao

class TripRepository(
    private val tripDao: TripDao,
    private val activityDao: ActivityDao
) {

    val allTrips: LiveData<List<Trip>> = tripDao.getAllTrips()

    suspend fun insertTrip(trip: Trip) = tripDao.insertTrip(trip)
    suspend fun updateTrip(trip: Trip) = tripDao.updateTrip(trip)
    suspend fun deleteTrip(trip: Trip) = tripDao.deleteTrip(trip)
    fun getActivitiesForTrip(tripId: Int): LiveData<List<TripActivity>> {
        return activityDao.getActivitiesForTrip(tripId)
    }
    suspend fun insertActivity(activity: TripActivity) = activityDao.insertActivity(activity)
    suspend fun deleteActivity(activity: TripActivity) = activityDao.deleteActivity(activity)
}

