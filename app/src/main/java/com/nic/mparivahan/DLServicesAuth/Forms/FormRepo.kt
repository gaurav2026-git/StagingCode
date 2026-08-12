package com.nic.mparivahan.DLServicesAuth.Forms

import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import okhttp3.RequestBody

class FormRepo constructor(private val retrofitService: FormsInterface) {

    fun form2Fun(requestBody: RequestBody, apl : String, db : String) =
        retrofitService.getForm2Data(apl, db)

    fun form1AFun(requestBody: RequestBody, apl : String, db : String) =
        retrofitService.getForm1AData(apl, db)

    fun form1Fun(requestBody: RequestBody, apl : String, db : String) =
            retrofitService.getForm1Data(apl, db)
}