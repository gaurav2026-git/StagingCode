package com.nic.mparivahan.Account.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory


    class VerifyMobileNumberUserRegisterModelFactory constructor(private val repository: CreateAccountRepoistory): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(VerifyMobileNumberUserRegisterViewModel::class.java))
            {
                VerifyMobileNumberUserRegisterViewModel(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }

