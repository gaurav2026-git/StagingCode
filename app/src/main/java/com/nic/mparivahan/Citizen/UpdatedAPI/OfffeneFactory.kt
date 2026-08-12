package com.nic.mparivahan.Citizen.UpdatedAPI

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider


class OfffeneFactory(private val repository: OffenceRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(OffenceModel::class.java)) {
            OffenceModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}