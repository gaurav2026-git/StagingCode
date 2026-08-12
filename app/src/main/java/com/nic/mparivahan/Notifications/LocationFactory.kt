package com.nic.mparivahan.Notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class LocationFactory(private val repository: LocationRepository) :
        ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(LocationViewModel::class.java)) {
            LocationViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}