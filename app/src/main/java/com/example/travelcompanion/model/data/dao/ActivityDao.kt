package com.example.travelcompanion.model.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.travelcompanion.model.TripActivity

@Dao
interface ActivityDao {
    @Query("SELECT * FROM trip_activities WHERE tripId = :tripId ORDER BY timestamp ASC")
    fun getActivitiesForTrip(tripId: Int): LiveData<List<TripActivity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: TripActivity)

    @Delete
    suspend fun deleteActivity(activity: TripActivity)
}
