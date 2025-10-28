package com.example.travelcompanion.ui

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.travelcompanion.model.TripActivity
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelcompanion.model.Trip
import com.example.travelcompanion.model.data.AppDatabase
import com.example.travelcompanion.model.data.TripRepository
import kotlinx.coroutines.launch
class TripsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TripRepository

    val allTrips: LiveData<List<Trip>>

    init {
        val database = AppDatabase.getDatabase(application)
        val tripDao = database.tripDao()
        val activityDao = database.activityDao()
        repository = TripRepository(tripDao, activityDao)
        allTrips = repository.allTrips
    }

    fun insertTrip(trip: Trip) = viewModelScope.launch { repository.insertTrip(trip) }
    fun updateTrip(trip: Trip) = viewModelScope.launch { repository.updateTrip(trip) }
    fun deleteTrip(trip: Trip) = viewModelScope.launch { repository.deleteTrip(trip) }
    fun getActivitiesForTrip(tripId: Int): LiveData<List<TripActivity>> {
        return repository.getActivitiesForTrip(tripId)
    }

    // gestione attività
    fun addActivity(activity: TripActivity) = viewModelScope.launch {
        repository.insertActivity(activity)
    }
}
