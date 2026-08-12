package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.UpdateMobileNoRespository
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileViewModel

class UpdateMobileNoViewFactory constructor(private val repository: UpdateMobileNoRespository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(UpdateMobileViewModel::class.java))
        {
            UpdateMobileViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}