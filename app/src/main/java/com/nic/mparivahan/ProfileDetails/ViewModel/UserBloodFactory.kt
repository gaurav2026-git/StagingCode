package com.nic.mparivahan.ProfileDetails.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.ProfileDetails.Repository.UserBloodRepository

class UserBloodFactory constructor(private val repository: UserBloodRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(UserBloodViewModel::class.java)) {
            UserBloodViewModel(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}