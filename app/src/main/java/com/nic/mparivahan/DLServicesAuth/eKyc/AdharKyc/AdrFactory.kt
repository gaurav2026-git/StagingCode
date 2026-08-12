package com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class AdrFactory(private val repository: AdrRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(AdhrViewModel::class.java)) {
            AdhrViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}