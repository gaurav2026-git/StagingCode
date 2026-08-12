package com.nic.mparivahan.VahanServices.VahanMultiService.Model

import androidx.annotation.Keep


@Keep
data class ServiceList(val purposeCode: Int, val selectService:Boolean)
data class ServiceListTO(val purposeCode: Int, val selectService:Boolean,val isEnable:Boolean)


