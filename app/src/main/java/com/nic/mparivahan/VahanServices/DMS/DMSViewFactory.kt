package com.nic.mparivahan.VahanServices.DMS

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository

class DMSViewFactory constructor(private val repository: DMSRepository): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(DmsViewModle::class.java))
            {
                DmsViewModle(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }


