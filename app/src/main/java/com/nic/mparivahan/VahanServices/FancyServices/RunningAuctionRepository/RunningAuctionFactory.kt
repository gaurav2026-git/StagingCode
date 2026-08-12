package com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyRepository
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyViewModel.AvailableFancyViewModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionViewModel.RunningAuctionViewModel

class RunningAuctionFactory constructor(private val repository: RunningAuctionRepository): ViewModelProvider.Factory  {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(RunningAuctionViewModel::class.java))
        {
            RunningAuctionViewModel(this.repository) as T
        }
        else
        {
            throw IllegalArgumentException("ViewModel Not Found")
        }
    }
}