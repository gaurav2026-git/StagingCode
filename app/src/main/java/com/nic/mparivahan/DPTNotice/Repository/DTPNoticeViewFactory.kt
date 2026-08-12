package com.nic.mparivahan.DPTNotice.Repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class DTPNoticeViewFactory constructor(private val repository: DPTNoticeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(DTPNoticeViewModel::class.java))
        {
            DTPNoticeViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}