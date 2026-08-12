package com.nic.mparivahan.Language.Modle

import androidx.annotation.Keep


@Keep
data class GetLanguageStrings(
    val langJSON: List<LangJSON>
)