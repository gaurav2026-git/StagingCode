package com.nic.mparivahan.Account.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.SignInRepository


    class ForgotMpinScreenModelFactory constructor(private val repository: SignInRepository): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(ForgotMpinScreenViewModel::class.java))
            {
                ForgotMpinScreenViewModel(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }

