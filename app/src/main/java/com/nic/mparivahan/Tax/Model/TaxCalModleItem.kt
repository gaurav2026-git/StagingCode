package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
 data class TaxCalModleItem
     (
     var amount: Double = 0.0,
     var amount1: Double = 0.0,
     var amount2: Double = 0.0,
     var status: Boolean = false,
     var fine: Double = 0.0,
     var gamount: Double = 0.0,
     var interest: Double = 0.0,
     var penalty: Double = 0.0,
     var rebate: Double = 0.0,
     var surcharge: Double = 0.0,
     var tax_FROM: String? = null,
     var tax_HEAD: String? = null,
     var tax_MODE: String? = null,
     var tax_UPTO: String?  = null,
     var listTaxModes: ArrayList<TaxModes>? = null,
     var pur_CD:String? = null,
     var timePeriod: Int = 0)



