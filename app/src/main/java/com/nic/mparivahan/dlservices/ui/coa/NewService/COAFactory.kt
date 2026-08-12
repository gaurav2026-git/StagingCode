package com.nic.mparivahan.dlservices.ui.coa.NewService

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class COAFactory constructor(private val repository: COARepo) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(CAOModelView::class.java)) {
            CAOModelView(this.repository) as T
        } else {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}