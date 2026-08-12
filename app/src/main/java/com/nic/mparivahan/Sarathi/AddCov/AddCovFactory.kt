package com.nic.mparivahan.Sarathi.AddCov

import androidx.lifecycle.ViewModel

import androidx.lifecycle.ViewModelProvider

class AddCovFactory(private val repository: AddCovRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(AddCovModel::class.java)) {
            AddCovModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}