package com.nic.mparivahan.VahanEkyc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository

class VahaneEkycViewFactory constructor(private val repository: VahanEkycRespository): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(VahanEkycViewModle::class.java))
            {
                VahanEkycViewModle(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }


