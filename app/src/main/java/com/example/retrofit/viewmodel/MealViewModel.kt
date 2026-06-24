package com.example.retrofit.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.data.model.Meal
import com.example.retrofit.data.remote.RetrofitInstance
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class MealViewModel : ViewModel() {

    var users by mutableStateOf<List<Meal>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun loadUsers() {

        viewModelScope.launch {

            isLoading = true

            try {

                users = RetrofitInstance
                    .api
                    .getMeals()


            } catch (e: Exception) {

                e.printStackTrace()

            } finally {

                isLoading = false
            }
        }
    }
}