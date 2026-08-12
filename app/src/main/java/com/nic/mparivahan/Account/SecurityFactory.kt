package com.nic.mparivahan.Account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Repository.SecurityRepo

class SecurityFactory (private val repository: SecurityRepo): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(SecurityViewModal::class.java))
        {
            SecurityViewModal(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}