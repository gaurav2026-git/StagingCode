package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
data class TaxPurCdDesc(
    val ac_fitted: String,
    val appl_no: String,
    val audio_fitted: String,
    val cubic_cap: Int,
    val dialogValue: String,
    val distance_run_in_quarter: Int,
    val domain_cd: Int,
    val fin_yr_sale_amt: Int,
    val floor_area: Int,
    val fuel: Int,
    val gcw: Int,
    val goods_to_carry: String,
    val height: Int,
    val hp: Int,
    val imported_vch: String,
    val issue_dt: String,
    val jorney_purpose: String,
    val ld_wt: Int,
    val length: Int,
    val listTaxModes: ArrayList<TaxModes>,
    val no_adv_units: String,
    val no_cyl: Int,
    val no_of_trips: Int,
    val off_cd: Int,
    val op_dt: String,
    val other_criteria: Int,
    val parking: String,
    val pmt_catg: Int,
    val pmt_no: String,
    val pmt_type: Int,
    val pur_cd: Int,
    val pur_descr: String,
    val purchase_dt: String,
    val rcpt_no: String,
    val region_covered: String,
    val regn_no: String,
    val regn_type: String,
    val remarks: String,
    val renderForm: Boolean,
    val replace_date: String,
    val route_class: Int,
    val route_length: Int,
    val sale_amt: Int,
    val seat_cap: Int,
    val service_type: Int,
    val sleeper_cap: Int,
    val stand_cap: Int,
    val state_cd: String,
    val taxBased: Boolean,
    val taxPurCdDescr: TaxPurCdDescr,
    val unld_wt: Int,
    val valid_from: String,
    val valid_upto: String,
    val vch_catg: String,
    val vch_purchase_as: String,
    val vh_class: Int,
    val video_fitted: String,
    val wheelbase: Int,
    val width: Int
) {
    data class TaxModes(
        val descr: String,
        val tax_mode: String
    )

    data class TaxPurCdDescr(
        val additionalProp1: String,
        val additionalProp2: String,
        val additionalProp3: String
    )
}