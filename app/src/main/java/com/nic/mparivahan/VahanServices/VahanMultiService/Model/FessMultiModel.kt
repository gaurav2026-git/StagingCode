package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.Fees

@Keep
data class FessMultiModel(val service_name:String,val arrayList: ArrayList<Fees>)
