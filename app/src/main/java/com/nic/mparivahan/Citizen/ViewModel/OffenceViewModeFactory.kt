package com.nic.mparivahan.Citizen.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository

class OffenceViewModeFactory(private val repository: OffenceSubmitRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(OffenceViewModel::class.java)) {
            OffenceViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}