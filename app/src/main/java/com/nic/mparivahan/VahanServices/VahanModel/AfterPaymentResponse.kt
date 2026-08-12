package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanPaymentModel.NocDto
import java.io.Serializable

@Keep

data class AfterPaymentResponse(
    val action_cd: String?,
    val facelesstransaction:Boolean?,
    val appl_no: String?,
    val channgeOfAdressDto: ChaangeOfAddressStatus?,
    val chassis: String?,
    val comp_cd: String?,
    val duplicateRCDto: dulicateRcResponseModle?,
    val fir_dt: String?,
    val fir_no: String?,
    val flow_slno: String?,
    val hpadto: HPAResModle?,
    val hptdto: HptTerResponse?,
    val idv: String?,
    val ins_from: String?,
    val ins_type: String?,
    val ins_upto: String?,
    val messege: String?,
    val nocDobj: NocDto?,
    val off_cd: String?,
    val off_descr: String?,
    val op_dt: String?,
    val owner_name: String?,
    val payment_mode: String?,
    val police_station: String?,
    val policy_no: String?,
    val pur_cd: String?,
    val rcp_dt: String?,
    val rcpt_NO: String?,
    val rcpt_amt: Double?,
    val rcpt_dt: String?,
    val reason: String?,
    val regn_date: String?,
    val regn_no: String?,
    val response_code: String?,
    val serviceDto: String?,
    val state_cd: String?,
    val state_header: String?,
    val status: String?,
    val status_desc: String?,
    val tax_mode: String?,
    val treasury_REF_NO: String?,
    val vh_class: String?

):Serializable