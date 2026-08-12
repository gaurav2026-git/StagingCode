package com.nic.mparivahan.LLServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class LlModelFactory(private val repository: LlRepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(LlViewModel::class.java)) {
            LlViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}