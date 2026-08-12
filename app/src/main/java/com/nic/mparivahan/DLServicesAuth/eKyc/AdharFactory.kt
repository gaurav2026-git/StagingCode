package com.nic.mparivahan.DLServicesAuth.eKyc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class AdharFactory(private val repository: AdharRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(AdharViewModel::class.java)) {
            AdharViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}