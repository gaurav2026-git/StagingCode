package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProStagingRespository

class VahanProStagViewFactory constructor(private val repository: VahanProStagingRespository ): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(VahanProStagViewModle ::class.java))
            {
                VahanProStagViewModle(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }


