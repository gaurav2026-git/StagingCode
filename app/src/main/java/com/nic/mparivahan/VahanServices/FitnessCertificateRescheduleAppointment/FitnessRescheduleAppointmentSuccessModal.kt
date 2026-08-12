package com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class FitnessRescheduleAppointmentSuccessModal (
    var appl_no: String = "",
    var state_cd: String? = "",
    var off_cd: Int? = 0,
    var book_dt: String? = "",
    var book_week_day: Int? = 0,
    var newMinDt: String? = "",
    var newMax_bookdt: String? = "",
    var dobj: DobjFitnessModal,
    var sel_services: ArrayList<String>,
    var services_app: String? = "",
    var total_bookserv: String? = "",
    var mobileNo: String? = "",
    var app_dobj: AppDobjFitnessModal,
    var minBookDate: String? = "",
    var dobjList: ArrayList<DobjListFitnessModal>,
    var avaibleSeat: Int? = 0,
    var prevbookList: ArrayList<PreviousBookingListModal>,
    var appt_cofigDobj: ApptCofigDobjFitnessModal,
    var isbefrApptFlow: Boolean,
    var owner_dobj: OwnerDobjFitnessModal,
    var gapDobj: GapDobjFitnessModal,
    var otpmobileno: String? = "",
    var otpnote: String? = "",
    var counter: Int? = 0,
    var mobile_otp: String? = "",
    var generate_otpValue: String? = "",
    var disableregenerateotp: Boolean,
    var weekenddisablevalue: Boolean
): Serializable