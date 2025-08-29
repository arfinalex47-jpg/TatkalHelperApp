package com.example.tatkalhelper.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PassengerDao {
    @Query("SELECT * FROM passengers ORDER BY name")
    fun all(): Flow<List<Passenger>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(p: Passenger): Long

    @Update
    suspend fun update(p: Passenger)

    @Delete
    suspend fun delete(p: Passenger)
}
