package com.example.pc06

import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AppViewModel : ViewModel() {

    var photo by mutableStateOf<Bitmap?>(value = null)
        private set

    var latitude by mutableStateOf<Double?>(value = null)
        private set

    var longitude by mutableStateOf<Double?>(value = null)
        private set

    var isLoading by mutableStateOf(value = false)
        private set

    var errorMessage by mutableStateOf<String?>(value = null)
        private set

    fun setPhoto(bitmap: Bitmap) {
        photo = bitmap
    }

    fun setLocation(lat: Double, lon: Double) {
        latitude = lat
        longitude = lon
        isLoading = false
        errorMessage = null
    }

    fun setLoadingState(value: Boolean) {
        isLoading = value
    }

    fun setError(message: String) {
        errorMessage = message
        isLoading = false
    }
}