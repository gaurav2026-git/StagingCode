package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnViewModal

class ServiceWithdrawnFactory(private val repository: ServiceWithdrawnRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(ServiceWithdrawnViewModal::class.java)) {
            ServiceWithdrawnViewModal(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}