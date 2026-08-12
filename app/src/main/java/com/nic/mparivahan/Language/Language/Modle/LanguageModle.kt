package com.nic.mparivahan.Language.Modle

import androidx.annotation.Keep


@Keep
data class LanguageModle(
    val langJSON: Any,
    val languages: List<Language>,
    val statusCode: String,
    val statusDesc: String
)