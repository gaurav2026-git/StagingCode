package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.UpdateMobileNoRespository
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobRespository
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateMobViewModel
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileViewModel

class UpdateMobileViewFactory constructor(private val repository: UpdateMobRespository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(UpdateMobViewModel::class.java))
        {
            UpdateMobViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}