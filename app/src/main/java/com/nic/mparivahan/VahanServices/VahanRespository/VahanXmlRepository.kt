package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.VahanServices.VahanService.VahanXmlService

class VahanXmlRepository constructor(private val retrofitService: VahanXmlService)
    {
        fun getDmsUrl( state_code: String,appl_no: String,rc_no: String,purpose_code:String) = retrofitService.getDmsUrl(state_code,appl_no,rc_no,purpose_code)
     }
