package com.nic.mparivahan.bulkChallan.wrap

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class bulkSecurity (private val repository: bulkrepo) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return if (modelClass.isAssignableFrom(BulkModel::class.java))
        {
            BulkModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }

}