package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import java.io.Serializable


@Keep

data class Latesttaxdetails(
    val tax_from: Any?,
    val tax_mode: String?,
    val tax_upto: Any?,
    val rcpt_dt: String,
    val tax_amt: Any?
    ):Serializable