package com.nic.mparivahan.Echallan.EchallanNew.Model

import android.os.Parcelable
import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Keep
@Parcelize
data class ChallanPaymentEligibilityModal(
    @SerializedName("payment_gateway")
    val payment_gateway: Int,
    @SerializedName("vehicleImpound")
    val vehicleImpound: Boolean,
    @SerializedName("paymentEligible")
    val paymentEligible: Int,
) : Parcelable
