package com.nic.mparivahan.DLServicesAuth.Forms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FormsModeFactory(private val repository: FormRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(FormsVM::class.java)) {
            FormsVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}