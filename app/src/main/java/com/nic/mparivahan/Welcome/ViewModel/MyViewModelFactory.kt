package com.nic.mparivahan.Welcome.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory

class MyViewModelFactory constructor(private val repository: VersionRepoitory): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(WelcomeViewModel::class.java))
        {
            WelcomeViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}