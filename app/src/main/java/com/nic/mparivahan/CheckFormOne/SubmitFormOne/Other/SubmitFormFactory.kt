package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class SubmitFormFactory(private val repository: SubmitFormRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(SubmitFormVM::class.java)) {
            SubmitFormVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}