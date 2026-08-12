package com.nic.mparivahan.pmRahatPack.models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PmRahatFactory(private val repository: PmRahatRepo) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(PmRahatModel::class.java)) {
            PmRahatModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}