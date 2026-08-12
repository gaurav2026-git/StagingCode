package com.nic.mparivahan.PushNoti

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class NotFactory constructor(private val repository: NotRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(NotVM::class.java)) {
            NotVM(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}