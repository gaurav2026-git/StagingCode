package com.nic.mparivahan.Language.Modle

import androidx.annotation.Keep
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice

@Keep
data class Language(
    val langActive: Boolean,
    val langCode: String,
    val langIcon: String,
    val langId: Int,
    val langName: String,
    val langOrder: Int,
    val langUpdatedBy: String,
    val langUpdatedOn: String,
    val langVersion: Double
): Comparable<Language> {
    override fun compareTo(other: Language): Int {
        if(langOrder==other.langOrder)
        {
            return 0
        }
        else if(langOrder>other.langOrder)
        {
            return 1
        }
        else
        {
            return -1
        }
    }
}