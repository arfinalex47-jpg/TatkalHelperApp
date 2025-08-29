package com.example.tatkalhelper.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "passengers")
data class Passenger(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val age: Int,
    val gender: String,
    val berthPref: String? = null,
    val idType: String? = null,
    val idNumber: String? = null,
    val mobile: String? = null
)
