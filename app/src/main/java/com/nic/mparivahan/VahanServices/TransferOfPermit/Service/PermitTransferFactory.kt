package com.nic.mparivahan.VahanServices.TransferOfPermit.Service

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.TransferOfPermit.Repository.PermitTransferRepo
import com.nic.mparivahan.VahanServices.TransferOfPermit.ViewModal.PermitTransferViewModal

class PermitTransferFactory constructor(private val repository: PermitTransferRepo): ViewModelProvider.Factory{

    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(PermitTransferViewModal::class.java))
        {
            PermitTransferViewModal(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}