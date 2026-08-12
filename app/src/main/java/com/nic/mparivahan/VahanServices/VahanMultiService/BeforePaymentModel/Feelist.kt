package com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel

import androidx.annotation.Keep


@Keep
data class Feelist(
    val disableDropDown: Boolean,
    val dueDate: String,
    val dueDateString: String,
    val exemptFeesAmount: Int,
    val exemptFineAmount: Int,
    val feeAmount: Int,
    val feeHeadDescr: String,
    val fineAmount: Int,
    val fromDate: String,
    val fromDateLable: String,
    val noOfApplications: String,
    val paymentId: String,
    val perRcpt: Boolean,
    val perTrans: Boolean,
    val purCd: Int,
    val readOnlyFee: Boolean,
    val renderFromDate: Boolean,
    val renderUptoDate: Boolean,
    val servicecharge: Int,
    val totalAmount: Int,
    val uptoDate: String,
    val uptoDateLable: String
):java.io.Serializable