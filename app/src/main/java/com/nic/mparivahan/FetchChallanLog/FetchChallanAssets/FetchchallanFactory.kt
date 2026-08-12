package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FetchchallanFactory constructor(private val repository: FetchchallanRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(FetchChallanVM::class.java))
        {
            FetchChallanVM(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}