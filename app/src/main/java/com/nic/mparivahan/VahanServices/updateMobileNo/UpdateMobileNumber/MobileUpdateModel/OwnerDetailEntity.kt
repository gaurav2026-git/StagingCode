package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel

import androidx.annotation.Keep


@Keep
data class OwnerDetailEntity(
    val regn_no: String?,
    val state_cd: String?,
    val state_name: String?,
    val owner_name:String?,
    val off_cd: String?,
    val off_name: String?,
    val purchase_dt: String?,
    val f_name: String?,
    val c_add1: String?,
    val c_add2: String?,
    val c_add3: String?,
    val c_district_name: String?,
    val c_state: String?,
    val c_state_name: String?,
    val p_add1: String?,
    val p_add2: String?,
    val p_add3: String?,
    val p_district_name: String?,
    val p_state: String?,
    val p_state_name: String?,
    val regn_type: String?,
    val vh_class_desc: String?,
    val vch_catg: String?,
    val fit_upto: String?,
    val regn_upto: String?,
    val norms_descr: String?,
    val regn_dt: String?,
    val fuel_descr: String?,
    val maker_name: String?,
    val model_name: String?,
    val catg_desc: String?,
    val chasi_no: String?,
    val eng_no: String?,
    val owner_sr: Int?,
    val vh_class: Int?,
    val seat_cap: Int?,



)