package com.nic.mparivahan.LLServices.editlearnerlicence.Service

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLLRepository
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLearnerViewModal

class EditLlServiceFactory(private val repository: EditLLRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(EditLearnerViewModal::class.java)) {
            EditLearnerViewModal(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}