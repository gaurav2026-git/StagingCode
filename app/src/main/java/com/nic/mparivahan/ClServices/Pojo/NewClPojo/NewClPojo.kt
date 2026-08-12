package com.nic.mparivahan.ClServices.Pojo.NewClPojo

import androidx.annotation.Keep

@Keep
data class NewClPojo(
    val NewCLAcknowledgement: ArrayList<NewCLAcknowledgement>,
    val status_code: String,
    val status_desc: String
)