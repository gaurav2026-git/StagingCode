package com.nic.mparivahan.Checkpost.CheckPostRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Checkpost.CheckPostViewModel.CheckPostViewModel


class CheckPostViewFactory  constructor(private val repository: CheckPostRepository): ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(CheckPostViewModel::class.java))
        {
            CheckPostViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }


}