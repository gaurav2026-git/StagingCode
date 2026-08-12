package com.nic.mparivahan.dlservices.RenewalCOA

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class RenCOAFactory constructor(private val repository: RenCOARepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(RenCOAVM::class.java)) {
            RenCOAVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}