package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.NexGenCons.NapixCons.Companion.vahanVersion
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import okhttp3.RequestBody

class VahanProRespository constructor(private val retrofitService: VahanProService) {
    fun getallowedservices(requestBody: RequestBody, currentTime: String) =
        retrofitService.getallowedservices(vahanVersion(), requestBody, currentTime)

    fun getStateMasterList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStateMasterList(vahanVersion(), requestBody, currentTime)

    fun getdistict(requestBody: RequestBody, currentTime: String) =
        retrofitService.getdistict(vahanVersion(), requestBody, currentTime)

    fun sendChangeOfAddress(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendChangeOfAddress(vahanVersion(), requestBody, currentTime)


    fun getFeesDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getFeesDetails(vahanVersion(), requestBody, currentTime)

    fun getBeforPaymentUrl(requestBody: RequestBody, currentTime: String) =
        retrofitService.getBeforPaymentUrl(vahanVersion(), requestBody, currentTime)

    //New Api for Before Payment Url
    fun getBeforPaymentUrl1(requestBody: RequestBody, currentTime: String) =
        retrofitService.getBeforPaymentUrl1(vahanVersion(), requestBody, currentTime)


    fun requestHptService(requestBody: RequestBody, currentTime: String) =
        retrofitService.requestHptService(vahanVersion(), requestBody, currentTime)


    fun gethptDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.gethptDetails(vahanVersion(), requestBody, currentTime)

    fun getNewHptDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getNewHptDetails(vahanVersion(), requestBody, currentTime)

    fun getReson(requestBody: RequestBody, currentTime: String) =
        retrofitService.getReson(vahanVersion(), requestBody, currentTime)

    fun requestForduplicateRc(requestBody: RequestBody, currentTime: String) =
        retrofitService.requestForduplicateRc(vahanVersion(), requestBody, currentTime)


    fun getSlotAppointmentAccDate(requestBody: RequestBody, currentTime: String) =
        retrofitService.getSlotAppointmentByDate(vahanVersion(), requestBody, currentTime)


    fun getCounterIdForSlotAppointment(request: RequestBody, currentTime: String) =
        retrofitService.getCounterIdForSlot(vahanVersion(), request, currentTime)

    fun checkPaymentStatusForSlot(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkPaymentStatusForSlot(vahanVersion(), requestBody, currentTime)


    fun saveSlotAppointment(request: RequestBody, currentTime: String) =
        retrofitService.saveSlotAppointmentDetails(vahanVersion(), request, currentTime)


    fun afterPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.afterPayment(vahanVersion(), requestBody, currentTime)


    fun getOwnerDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getOwnerDetails(vahanVersion(), requestBody, currentTime)

    fun getNocReasonData(requestBody: RequestBody, currentTime: String) =
        retrofitService.getNocReasonData(vahanVersion(), requestBody, currentTime)

    fun getRtoNameForNoc(requestBody: RequestBody, currentTime: String) =
        retrofitService.getRtoNameForNoc(vahanVersion(), requestBody, currentTime)

    fun submitRequestForNocDraft(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitRequestForNocDraft(vahanVersion(), requestBody, currentTime)

    fun submitFinalRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitFinalRequest(vahanVersion(), requestBody, currentTime)

    fun checkStateCoustomization(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkStateCoustomization(vahanVersion(), requestBody, currentTime)

    fun checkSlotEligibility(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkSlotEligibility(vahanVersion(), requestBody, currentTime)

    fun getAadMobCheck(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAadMobCheck(vahanVersion(), requestBody, currentTime)

    fun getAadharFacelessAppCheck(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAadharFacelessAppCheck(vahanVersion(), requestBody, currentTime)

    fun getFormsDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getFormDetails(
            vahanVersion(), requestBody, currentTime
        )

    fun requestForBefoPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.requestForBefoPayment(
            vahanVersion(), requestBody, currentTime
        )

    fun getValidateregandchasino(requestBody: RequestBody, currentTime: String) =
        retrofitService.getValidateregandchasino(vahanVersion(), requestBody, currentTime)

    fun getStateCode(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStateCode(vahanVersion(), requestBody, currentTime)

    fun getRcValues(requestBody: RequestBody, currentTime: String) =
        retrofitService.getRcValues(vahanVersion(), requestBody, currentTime)

    fun checkHold(requestBody: RequestBody, currentTime: String) = retrofitService.checkhold(
        vahanVersion(), requestBody, currentTime
    )

    fun validateAadhaar(requestBody: RequestBody, currentTime: String) =
        retrofitService.validateAadhaar(
            vahanVersion(), requestBody, currentTime
        )

    fun eSign(requestBody: RequestBody, currentTime: String) =
        retrofitService.eSign("/v1.1", requestBody, currentTime)

    fun downloadNoc(requestBody: RequestBody, currentTime: String) = retrofitService.downloadNoc(
        vahanVersion(), requestBody, currentTime
    )

    fun getclassDes(requestBody: RequestBody, currentTime: String) =
        retrofitService.getclassDes(vahanVersion(), requestBody, currentTime)


    fun getRtoNameForFancy(stateName: String) =
        retrofitService.getRtoNameForFancy("https://staging.parivahan.gov.in/fancyapi/rto-code/" + stateName)

    //Used in Echallan Class open
    fun fetchMobileNoFromVehicle(requestBody: RequestBody, currentTime: String) =
        retrofitService.getMobileNoFromVehicle(vahanVersion(), requestBody, currentTime);

    fun getAadMobCheckV1(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAadMobCheckV1(vahanVersion(), requestBody, currentTime)

    fun vahanGenerateOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.vahanGenerateOtp(vahanVersion(), requestBody, currentTime)

    fun vahanVerifyOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.vahanVerifyOtp(vahanVersion(), requestBody, currentTime)

    fun checkStateCoustomPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkStateCoustomPermit(vahanVersion(), requestBody, currentTime)


    //Used for Fitness Reschedule Appointment
    fun getAppointmentDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getApplicationDetails(vahanVersion(), requestBody, currentTime)

    fun getAppointmentSlot(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAppointmentSlot(vahanVersion(), requestBody, currentTime)

    fun insertRescheduleAppointment(requestBody: RequestBody, currentTime: String) =
        retrofitService.insertRescheduleAppointment(vahanVersion(), requestBody, currentTime)

    fun getTaluka(requestBody: RequestBody, currentTime: String) =
        retrofitService.getTalukaForAp(vahanVersion(), requestBody, currentTime)
}
