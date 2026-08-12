package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.*


@Keep
data class MultiServiceBeforePaymentRequest(
    val aadhaartxno: String,
    val aadharauth: String,
    val appl_no: String,
    val application_status: Boolean,
    val channgeOfAdressDto: ChanngeOfAdressDto?,
    val chasi_no: String,
    val comp_cd: Int,
    val durcdto: Durcdto?,
    val feelist: List<Feelist>?,
    val fir_dt: String?,
    val fir_no: String?,
    val fromScheduler: Boolean,
    val hpaDto: HpaDto?,
    val hptDto: HptDto?,
    val idv: Int,
    val ins_from: String?,
    val ins_type: Int,
    val ins_upto: String?,
    val isscheduler: Boolean,
    val msg: String?,
    val multiServiceDto: MultiServiceDto?,
    val nofees: Boolean,
    val off_cd: Int,
    val op_dt: String,
    val police_station: String,
    val policy_no: String,
    val purCodList:ArrayList<Int>,
    val pur_cd: Int,
    val rcp_dt: String?,
    val rcpt_NO: String?,
    val rcpt_amt: Int,
    val reason: Int,
    val regn_no: String,
    val service_charge: Int,
    val state_cd: String?,
    val state_header: String?,
    val status: String?,
    val tax_mode: String?,
    val transferOwnershipDto: com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.TransferOwnershipDto?,
    val vh_class: Int?
):java.io.Serializable