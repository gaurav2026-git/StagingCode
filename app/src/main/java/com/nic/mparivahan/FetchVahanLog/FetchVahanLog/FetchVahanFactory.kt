package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FetchVahanFactory constructor(private val repository: VahanLogRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(FetchVahanVM::class.java))
        {
            FetchVahanVM(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}