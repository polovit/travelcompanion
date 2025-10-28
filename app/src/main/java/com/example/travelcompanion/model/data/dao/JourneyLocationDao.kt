package com.example.travelcompanion.model.data.dao
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.travelcompanion.model.data.entities.JourneyLocation

@Dao
interface JourneyLocationDao {

    @Insert
    suspend fun insertLocation(location: JourneyLocation)

    @Query("SELECT * FROM journey_location WHERE timestamp BETWEEN :start AND :end ORDER BY timestamp")
    suspend fun getLocationsBetween(start: Long, end: Long): List<JourneyLocation>

    @Query("SELECT COUNT(DISTINCT tripId) FROM journey_location")
    suspend fun getDistinctCitiesCount(): Int

    @Query("SELECT * FROM journey_location WHERE timestamp BETWEEN :start AND :end ORDER BY timestamp ASC")
    suspend fun getAllBetween(start: Long, end: Long): List<JourneyLocation>


}
