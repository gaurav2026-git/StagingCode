package com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusViewModel.AuctionStatusViewModel

class AuctionStatusModelFactory(private val repository: AuctionStatusRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T
    {
        return if (modelClass.isAssignableFrom(AuctionStatusViewModel::class.java))
        {
            AuctionStatusViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}


