package com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FetchSarFactory constructor(private val repository: fetchSarathiRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(FetchSarathVMi::class.java))
        {
            FetchSarathVMi(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}