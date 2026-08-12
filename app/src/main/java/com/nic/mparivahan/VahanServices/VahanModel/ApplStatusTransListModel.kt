package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep


@Keep

data class ApplStatusTransListModel(
    val detaillist : ArrayList<ApplStatusDetailsListModel>,
    val currentlist : ArrayList<ApplStatusCurrentListModel>
):java.io.Serializable
