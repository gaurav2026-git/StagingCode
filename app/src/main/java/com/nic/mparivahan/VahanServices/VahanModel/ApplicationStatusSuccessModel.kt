package com.nic.mparivahan.VahanServices.VahanModel

import androidx.annotation.Keep

@Keep

data class ApplicationStatusSuccessModel(
    val transList : ArrayList<ApplStatusTransListModel>
):java.io.Serializable
