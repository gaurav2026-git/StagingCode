package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanRespository.VahanXmlRepository

class VahanViewXmlMFactory constructor(private val repository: VahanXmlRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(VahanXmlViewModle::class.java)) {
            VahanXmlViewModle(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


