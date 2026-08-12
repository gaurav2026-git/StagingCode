package com.nic.mparivahan.VahanServices.ApplicationStatusModel

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class Currentlist
(
       val applnolist: List<Applnolist>

): Serializable