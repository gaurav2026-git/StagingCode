package com.nic.mparivahan.DLServicesAuth.Wrapper

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class SarthiEkycViewFactory constructor(private val repository: SarthiEkycRespository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(SarthiEkycViewModel::class.java))
        {
            SarthiEkycViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


