package com.example.travelcompanion.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.travelcompanion.model.TripActivity
import com.example.travelcompanion.model.data.AppDatabase
import com.example.travelcompanion.model.data.TripRepository
import kotlinx.coroutines.launch

class ActivitiesViewModel(application: Application) : AndroidViewModel(application) {

        private val repository: TripRepository

        init {
                val db = AppDatabase.getDatabase(application)
                repository = TripRepository(db.tripDao(), db.activityDao())
        }

        fun getActivitiesForTrip(tripId: Int): LiveData<List<TripActivity>> {
                return repository.getActivitiesForTrip(tripId)
        }

        fun insertActivity(activity: TripActivity) = viewModelScope.launch {
                repository.insertActivity(activity)
        }

        fun deleteActivity(activity: TripActivity) = viewModelScope.launch {
                repository.deleteActivity(activity)
        }
}
