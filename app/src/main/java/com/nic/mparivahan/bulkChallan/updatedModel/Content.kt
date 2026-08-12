package com.nic.mparivahan.bulkChallan.updatedModel

import androidx.annotation.Keep

@Keep
data class Content(
    val aitpUpto: String,
    val cngkitUpto: String,
    val fitUpto: String,
    val insUpto: String,
    val ishypothetical: Boolean,
    val nptUpto: String,
    val offCd: Int,
    val officeName: String,
    val permitUpto: String,
    val puccUpto: String,
    val regNo: String,
    val regnUpto: String,
    val stateCd: String,
    val stateName: String,
    val taxUpto: String,
    val vltdUpto: String
)