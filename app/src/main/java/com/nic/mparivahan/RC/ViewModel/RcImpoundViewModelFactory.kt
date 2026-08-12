package com.nic.mparivahan.RC.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.RC.Repository.RcImpoundRepository

class RcImpoundViewModelFactory (private val repository: RcImpoundRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(RcImpoundModel::class.java))
        {
            RcImpoundModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}