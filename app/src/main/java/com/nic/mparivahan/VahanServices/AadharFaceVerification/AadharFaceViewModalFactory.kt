package com.nic.mparivahan.VahanServices.AadharFaceVerification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class AadharFaceViewModalFactory(private val repository: AadharFaceRespository) :
    ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(AadharFaceViewModal::class.java)) {
            AadharFaceViewModal(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}