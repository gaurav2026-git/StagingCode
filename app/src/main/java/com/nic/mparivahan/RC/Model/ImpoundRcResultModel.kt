package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep

data class ImpoundRcResultModel(
     val impound_type: String = "",
     val document: String = "",
     val doc_impound_type:String=""

)
