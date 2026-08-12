package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep


@Keep

data class UserLoginModel(
    val statusCode: String?,
    val statusDesc: String?,
    val token: String?

  //  val mparCitizenUser: UserLoginCitizenModel
)
