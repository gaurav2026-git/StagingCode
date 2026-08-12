package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel.TOCommonViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle

class TOCommonViewFactory constructor(private val repository: TOCommonRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(TOCommonViewModel::class.java))
        {
            TOCommonViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


