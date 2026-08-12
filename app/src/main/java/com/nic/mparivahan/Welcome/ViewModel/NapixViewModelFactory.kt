package com.nic.mparivahan.Welcome.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory

class NapixViewModelFactory constructor(private val repository: NapixRepoitory): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(NapixViewModel::class.java))
        {
            NapixViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}