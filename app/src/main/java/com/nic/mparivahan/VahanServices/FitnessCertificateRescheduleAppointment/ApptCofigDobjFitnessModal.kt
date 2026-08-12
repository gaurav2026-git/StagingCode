package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep

@Keep
data class ApptCofigDobjFitnessModal(
    var state_cd: String? = "",
    var is_multiple_slot_allowed: Boolean,
    var is_specific_bookTime_allowed: Boolean,
    var is_Class_grp_quota_allowed: Boolean,
    var max_book_reschdule_no: Int,
    var max_Counter_allowed: Int,
    var max_ReleaseApptTime: String? = "",
    var appt_payment_notdone: String? = "",
    var is_autorechholiday: Boolean,
    var catg_wise_class_allowed: Boolean,
    var applWise_rescheduled: Boolean,
    var lockdownReschAllowed: Boolean,
    var appt_pur_cd_allowed: String? = "",
    var lockdown_period_from: String? = "",
    var lockdown_period_upto: String? = "",
    var skip_inward_purcd: String? = "",
    var location_address_allowed: Boolean,
    var datewise_pur_cd_config: String? = "",
    var reschedule_period_purcd_allowed: String? = "",
    var reschedule_period_in_month: Int,
    var reschdule_with_maxdays_allowed: Boolean,
    var reschedulewithOTP: Boolean,
    var weekend_disabled: Boolean
) :java.io.Serializable
