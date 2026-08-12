package com.nic.mparivahan.dlservices.DupChangeAdd

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class DupChangeAddFactory constructor(private val repository: DupChangeAddRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(DupChangeAddVM::class.java)) {
            DupChangeAddVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}