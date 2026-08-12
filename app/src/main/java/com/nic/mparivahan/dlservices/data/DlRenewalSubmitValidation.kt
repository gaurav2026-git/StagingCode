package com.nic.mparivahan.dlservices.data

import android.util.Log
import java.lang.Exception
import java.util.HashMap

class DlRenewalSubmitValidation {

    companion object{

        fun checkTranslationEligibility(existing_state: String, application_state: String?,
                                        last_Endorse_rto: String, application_rto: String?,
                                        StateCustomization: String, Change_ofAddress: String): Map<String?, String?>? {

            var map: MutableMap<String?, String?>? = null
            if (existing_state.equals(application_state, ignoreCase = true) && last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("Y", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-1")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("Y", ignoreCase = true) && Change_ofAddress.equals(
                    "N",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-2")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("N", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-3")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    map["515"] = "Change of Address in DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("N", ignoreCase = true) && Change_ofAddress.equals(
                    "N",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-4")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("Y", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-5")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    map["515"] = "Change of Address in DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("Y", ignoreCase = true) && Change_ofAddress.equals(
                    "N",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-6")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("N", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-7")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    map["515"] = "Change of Address in DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("N", ignoreCase = true) && Change_ofAddress.equals(
                    "N",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-8")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (!existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("Y", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-9")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    map["515"] = "Change of Address in DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else if (!existing_state.equals(
                    application_state,
                    ignoreCase = true
                ) && !last_Endorse_rto.equals(
                    application_rto,
                    ignoreCase = true
                ) && StateCustomization.equals("N", ignoreCase = true) && Change_ofAddress.equals(
                    "Y",
                    ignoreCase = true
                )
            ) {
                Log.e("Case:", "Case-10")
                try {
                    map = HashMap()
                    map["514"] = "Renewal of DL"
                    map["515"] = "Change of Address in DL"
                    return map
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                Log.e("Case:", "Case-11(not found)")
                map = HashMap()
                map["204"] = "204"
                return map
            }
            return map
        }
    }

}