package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class vahanOnlineCheck(
    val allowservice_fitnessinvalid: String,
    val allowservice_insuranceinvalid: String,
    val allowservice_rcvalidinvalid: String,
    val allowservice_taxinvalid: String,
    val allowservice_whenblacklist: String,
    val any_where_rto_district_mapping: Any,
    val challanpndingrestrictpur_cd: String,
    val fee_exempt_owner_cd: String,
    val fitnessskipcheck: String,
    val govvehiclecheck: String,
    val hptcheck_skip_pur_cd: Any,
    val hsrp_mandatory: Boolean,
    val isncrbblacklist: String,
    val mobile_no_checkduration: Int,
    val mobile_no_checklimit: Int,
    val mvtax_notpermittedpurcd: String,
    val ownercdinsuranceexempt: String,
    val permitpurcondtion: String,
    val rrWithTax: Boolean,
    val service_alert_message: Any,
    val service_allowed_with_pending_appl: Any,
    val service_auth_mode: String,
    val service_resume: String,
    val service_stop: Any,
    val servicecombination: Any,
    val state_cd: String,
    val tax_nid_days: Int,
    val taxrestrictedsaleamt: Boolean,
    val taxskipcondition: String,
    val zero_vtfee_pur_cd: Any
)