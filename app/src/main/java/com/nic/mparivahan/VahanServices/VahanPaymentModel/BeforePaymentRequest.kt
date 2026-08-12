package com.nic.mparivahan.VahanServices.VahanPaymentModel

import androidx.annotation.Keep
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DataX
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.Data
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import java.io.Serializable

@Keep

data class BeforePaymentRequest(
    val chasi_no: String?,
    val nofees: Boolean?,
    val aadharauth: String,
    val appl_no: String?,
    val channgeOfAdressDto: ChaangeOfAddressStatus?,
    val comp_cd: Int,
    val durcdto: dulicateRcResponseModle?,
    val fir_dt: String,
    val fir_no: String,
    val hpaDto: HPAResModle?,
    val hptDto: HptTerResponse?,
    val idv: Int,
    val ins_from: String?,
    val ins_type: Int,
    val ins_upto: String?,
    val msg: String,
    val nocDto: NocDraftResponse?,
    val off_cd: String,
    val op_dt: String,
    val police_station: String,
    val policy_no: String,
    val pur_cd: String,
    val rcp_dt: String?,
    val rcpt_NO: String?,
    val rcpt_amt: Double?,
    val reason: Int,
    val regn_no: String,
    val state_cd: String,
    val state_header: String,
    val status: String,
    val tax_mode: String,
    val vh_class: Int?,
    val dupfitDto: DuplicateFitessDraft?,
    val rcCanceldto: Data?,
    val rcSurrenderdto: com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.Data?,
    val dupPermitDto: DataX?,
    val rcReleaseDto: com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.Data?,
    val permitHomeAuthdto: com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.Data?,
    val aadhaartxno: String?,
    val tempPermitdto: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data?,
    val miscellaneousDto: com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.Data?,
    val renPermitdto: com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.Data?,
    val specialPermitdto: com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.Data?,
    val transferOfPermitDraft: com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.DraftPermitDataModal?
) : Serializable