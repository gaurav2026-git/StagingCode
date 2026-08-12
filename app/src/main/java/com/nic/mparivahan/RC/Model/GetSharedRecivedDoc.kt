package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep

@Keep

data class GetSharedRecivedDoc(
    val receivedDocs: List<ReceivedDoc>,
    val sharedDocs: List<SharedDoc>,
    val statusCode: String,
    val statusDesc: String
)