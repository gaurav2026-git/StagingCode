package com.nic.mparivahan.DLServicesAuth.CheckEligibility

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DLServicesAuth.Forms.FormsVM

class FormEligFactory(private val repository: FormElRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(FormEligVM::class.java)) {
            FormEligVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}