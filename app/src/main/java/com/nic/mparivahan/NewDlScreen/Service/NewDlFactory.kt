package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlViewModal

class NewDlFactory(private val repository: NewDlRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(NewDlViewModal::class.java)) {
            NewDlViewModal(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}