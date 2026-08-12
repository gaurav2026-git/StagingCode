package com.nic.mparivahan.Citizen.Repository

import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class OffenceSubmitRepository constructor(private val retrofitService: OffenceInterface) {

    fun getLastViolation(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLastViolation(
            NapixCons.getNexgenTraffic() + "service/getLastReportedViolation",
            requestBody,
            currentTime
        )

    fun getDashboardRecords(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDashboardRecords(
            NapixCons.getNexgenTraffic() + "service/countByStatus",
            requestBody,
            currentTime
        )

    fun getAccDashboardRecords(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccDashboardRecords(requestBody, currentTime)

    fun getStates(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStates(
            NapixCons.getNexGenMaster() + "service/getStateMaster",
            requestBody,
            currentTime
        )

    fun submitOffenceRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitOffenceReport(
            NapixCons.getNexgenTraffic() + "service/reportCitizenViolation",
            requestBody,
            currentTime
        )

    fun getOffenceDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getOffenceList(
            NapixCons.getNexgenTraffic() + "service/getReportedViolations",
            requestBody,
            currentTime
        )

    fun submitOffenceFeedBack(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitOffenceFeedBack(
            NapixCons.getNexgenTraffic() + "service/saveViolationFeedback",
            requestBody,
            currentTime
        )


    fun getChangedOffences(requestBody: RequestBody, currentTime: String) =
        retrofitService.getOffencesChanged(
            NapixCons.getNexGenMaster() + "service/getOffences",
            requestBody,
            currentTime
        )

    fun submitAccRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitAccidentReport(requestBody, currentTime)

    fun getAccidentDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccidentList(requestBody, currentTime)

    fun saveAccidentFeedback(requestBody: RequestBody, currentTime: String) =
        retrofitService.saveAccidentFeedback(requestBody, currentTime)

    fun getAccidentFeedbacks(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccidentFeedback(requestBody, currentTime)

    fun getTrafficFeedback(requestBody: RequestBody, currentTime: String) =
        retrofitService.getTrafficFeedback(
            NapixCons.getNexgenTraffic() + "service/getViolationFeedBack",
            requestBody,
            currentTime
        )

    fun getViolationEvidence(requestBody: RequestBody, currentTime: String) =
        retrofitService.getViolationEvidence(
            NapixCons.getNexgenTraffic() + "service/getViolationEvidence",
            requestBody,
            currentTime
        )

    fun getAccidentViolationEvidence(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccidentViolationEvidence(requestBody, currentTime)

    fun getLastAccident(requestBody: RequestBody, currentTime: String) =
        retrofitService.getLastAccident(requestBody, currentTime)

    fun verifyVehicleNo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getVerifyVehicleNo(
            NapixCons.getNexgenNrapi() + "service/verifyRC",
            requestBody,
            currentTime
        )

    // new API changes
    fun getAccDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccList(requestBody, currentTime)
}