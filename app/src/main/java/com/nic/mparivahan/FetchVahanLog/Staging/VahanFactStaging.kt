package com.nic.mparivahan.FetchVahanLog.Staging

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.FetchVahanVM

class VahanFactStaging constructor(private val repository: VahanLogRepoStaging) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(VahanVMStaging::class.java)) {
            VahanVMStaging(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}