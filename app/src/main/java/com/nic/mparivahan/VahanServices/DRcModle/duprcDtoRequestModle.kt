package com.nic.mparivahan.VahanServices.DRcModle

import androidx.annotation.Keep

@Keep
data class duprcDtoRequestModle(
        val appl_no: String,
        val comp_cd: Int = 22,
        val duprcDto: DuprcDto,
        val fir_dt: String,
        val fir_no: String,
        val idv: Int = 0,
        val ins_from: String,
        val ins_type: Int=1,
        val ins_upto: String,
        val msg: String,
        val off_cd: String,
        val op_dt: String,
        val police_station: String,
        val policy_no: String,
        val pur_cd: Int=0,
        val rcp_dt: String,
        val rcpt_NO: String,
        val rcpt_amt: Int=0,
        val reason: String,
        val regn_no: String,
        val state_cd: String,
        val state_header: String,
        val status: String,
        val tax_mode: String="L",
        val vh_class: Int
)