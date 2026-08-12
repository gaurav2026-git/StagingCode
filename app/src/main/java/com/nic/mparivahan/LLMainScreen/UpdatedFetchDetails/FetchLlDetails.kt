package com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails

import androidx.annotation.Keep
import java.io.Serializable

@Keep
data class FetchLlDetails(
    val ApplicantAddress: ApplicantAddress,
    var DateOfBirth: String,
    val FullName: String,
    val LLDetails: List<LLDetail>,
    val MobileNumber: String,
    val RTO: RTO,
    val State: State,
    val bloodgroup: String,
    val covobj: List<Covobj>,
    val dateOfIssue: String,
    val gender: String,
    val learningLicence: String,
    val photo: String,
    val rel: String,
    val signature: String
): Serializable