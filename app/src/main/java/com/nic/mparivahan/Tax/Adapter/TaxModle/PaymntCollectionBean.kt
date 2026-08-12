package com.nic.mparivahan.Tax.Adapter.TaxModle

data class PaymntCollectionBean(
    val amount: Int,
    val bank_name: String,
    val branch: String,
    val dated: String,
    val instrument: String,
    val number: String,
    val validationMessage: String
)