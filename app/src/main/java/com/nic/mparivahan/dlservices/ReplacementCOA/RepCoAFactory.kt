package com.nic.mparivahan.dlservices.ReplacementCOA

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class RepCoAFactory constructor(private val repository: RepCOARepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(RepCOAVM::class.java)) {
            RepCOAVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}