package com.nic.mparivahan.VahanServices.CompoundingFee.ComModle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.HPA.Repo.HpaRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository

class ComFactory constructor(private val repository: ComRespository): ViewModelProvider.Factory
    {
        override fun <T : ViewModel> create(modelClass: Class<T>): T
        {
            return if (modelClass.isAssignableFrom(ComViewModle::class.java))
            {
                ComViewModle(this.repository) as T
            }
            else
            {
                throw IllegalArgumentException("ViewModel Not Found")
            }
        }
    }


