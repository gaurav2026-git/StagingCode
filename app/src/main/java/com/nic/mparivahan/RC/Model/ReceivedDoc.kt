package com.nic.mparivahan.RC.Model

import androidx.annotation.Keep


@Keep

data class ReceivedDoc(
    val shrdCreatedAt: String?,
 //   val shrdDelatedAt: Any,
  //  val shrdDeletedBy: Any,
    val shrdDocNumber: String?,
    val shrdDocType: String?,
    val shrdExpireOn: String?,
    val shrdFromCtz: Long?,
    val shrdId: Long?,
    val shrdNdays: Int?,
    val shrdStatus: Int?,
    val shrdToCtz: Long?,
  //  val shrdUpdatedAt: Any,
    val shrdDocId:Long?
)