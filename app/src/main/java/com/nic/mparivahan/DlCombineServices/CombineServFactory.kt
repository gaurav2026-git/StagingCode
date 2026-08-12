package com.nic.mparivahan.DlCombineServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class CombineServFactory constructor(private val repository: CombineRepo) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return if (modelClass.isAssignableFrom(CombineViewModel::class.java)){
            CombineViewModel(this.repository) as T
        }else{
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }

}