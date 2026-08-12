package com.nic.mparivahan.VahanServices.CompoundingFee.ComModle

import androidx.annotation.Keep

@Keep

data class Fees(
    val disableDropDown: Boolean,
    val dueDate: Any,
    val dueDateString: Any,
    val exemptFeesAmount: Double,
    val exemptFineAmount: Double,
    val feeAmount: Int,
    val feeHeadDescr: String,
    val fineAmount: Double,
    val fromDate: Any,
    val fromDateLable: Any,
    val noOfApplications: Any,
    val paymentId: Any,
    val perRcpt: Boolean,
    val perTrans: Boolean,
    val purCd: Int,
    val readOnlyFee: Boolean,
    val renderFromDate: Boolean,
    val renderUptoDate: Boolean,
    val totalAmount: Double,
    val uptoDate: Any,
    val uptoDateLable: Any
):java.io.Serializable