package com.nic.mparivahan.Welcome.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Welcome.Repository.LanguageRepository
import com.nic.mparivahan.Welcome.ViewModle.LanguageViewModle

class LanguageModelFactory constructor(private val repository: LanguageRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(LanguageViewModle::class.java))
        {
            LanguageViewModle(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}