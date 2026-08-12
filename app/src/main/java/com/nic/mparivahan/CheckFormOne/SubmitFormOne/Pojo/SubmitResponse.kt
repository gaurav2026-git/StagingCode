package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Pojo
import androidx.annotation.Keep

@Keep

data class SubmitResponse(
    val foneObject: List<FoneObject>,
    val status_code: String,
    val status_desc: String
)