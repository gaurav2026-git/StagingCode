package com.nic.mparivahan.Citizen.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Citizen.Repository.ItmsStateMasterRep
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository

class ItmsViewModeFactory(private val repository: ItmsStateMasterRep) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(ItmsMasterViewModel::class.java)) {
            ItmsMasterViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}