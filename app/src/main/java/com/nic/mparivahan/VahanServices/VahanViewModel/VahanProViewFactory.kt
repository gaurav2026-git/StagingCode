package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository

class VahanProViewFactory constructor(private val repository: VahanProRespository): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(VahanProViewModle::class.java))
            {
                VahanProViewModle(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }


