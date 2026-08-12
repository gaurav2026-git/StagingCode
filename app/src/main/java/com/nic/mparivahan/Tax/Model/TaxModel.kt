package com.nic.mparivahan.Tax.Model

import androidx.annotation.Keep


@Keep
class TaxModel : ArrayList<TaxModel.TaxModelItem>()
{
    data class TaxModelItem(
        val amount:  Double? = 0.0,
        val amount1:  Double? = 0.0,
        val amount2:  Double? = 0.0,
        val applicationstatus: String? = "",
        val fine:  Double? = 0.0,
        val g_TAX_UPTO: String? = "",
        val gamount:  Double? = 0.0,
        val interest:  Double? = 0.0,
        val pay_due_date: String? = "",
        val penalty:  Double? = 0.0,
        val prv_ADJ:  Double? = 0.0,
        val pur_CD:  Double? = 0.0,
        val rcpt_dt: String? = "",
        val rebate:  Double? = 0.0,
        val receipt_no: String? = "",
        val sr_no:  Double? = 0.0,
        val surcharge:  Double = 0.0,
        val tax_EXAM_UPTO: String? = "",
        val tax_FROM: String? = "",
        val tax_HEAD: String? = "",
        val tax_MODE: String? = "",
        val tax_UPTO: String? = "",
        val tax_clear_upto: String? = "",
        val tax_from_date: String? = "",
        val tax_upto_date: String? = "",
        val transaction_no: String? = ""
    )
}