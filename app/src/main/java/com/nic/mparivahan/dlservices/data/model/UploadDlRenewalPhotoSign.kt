package com.nic.mparivahan.dlservices.data.model

import androidx.annotation.Keep


@Keep

data class UploadDlRenewalPhotoSignReqeust(val requestBody: String, val param: String)

@Keep
data class UploadPhotoSignReqeust(var aiApplno: String, var dateOfBirth: String, var statecode: String,
                                  var aiphotos: String, var aiSignatures: String) {
    /*override fun toString(): String {
        return "{\"applNumber\"=\"$applNumber\", \"dob\"=\"$dob\", \"stateCd\"=\"$stateCd\"," +
                " \"aiphotos\"=\"$aiphotos\", \"aiSignatures\"=\"$aiSignatures\" }"
    }*/
}