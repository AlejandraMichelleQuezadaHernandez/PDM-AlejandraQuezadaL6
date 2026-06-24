package com.example.retrofit.data.remote

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import com.example.retrofit.data.model.Meal
import retrofit2.http.GET

interface ApiService {
    val stateLoading by mutableStateOf("")

    @GET("Meal")
    suspend fun getMeals(): List<Meal>

}