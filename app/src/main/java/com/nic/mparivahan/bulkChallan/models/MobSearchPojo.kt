package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class MobSearchPojo(
    val apiMessage: ApiMessage,
    val `data`: ArrayList<Data>
)