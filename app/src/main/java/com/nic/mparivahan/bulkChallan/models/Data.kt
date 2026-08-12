package com.nic.mparivahan.bulkChallan.models

import androidx.annotation.Keep

@Keep
data class Data(
    val stateCd: String,
    val regNo: String,
    val stateName: String,
    val officeName: String,
    val offCd: Int,
    val ishypothetical: Boolean,
    val vltdUpto: String,
    val cngkitUpto: String,
    val regnUpto: String,
    val fitUpto: String,
    val taxUpto: String,
    val insUpto: String,
    val puccUpto: String,
    val permitUpto: String,
    val aitpUpto: String,
    val nptUpto: String
)