package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep

@Keep
data class OwnerDobjFitnessModal(
    var state_cd: String,
    var state_name: String,
    var off_cd: Int,
    var off_name: String,
    var regn_no: String,
    var regn_dt: String,
    var purchase_dt: String,
    var owner_sr: String,
    var owner_name: String,
    var f_name: String,
    var owner_cd: String,
    var owner_cd_descr: String,
    var regn_type: String,
    var regn_type_descr: String,
    var vh_class: Int,
    var vh_class_desc: String,
    var vch_catg: String,
    var chasi_no: String,
    var eng_no: String,
    var status: String,
) :java.io.Serializable
