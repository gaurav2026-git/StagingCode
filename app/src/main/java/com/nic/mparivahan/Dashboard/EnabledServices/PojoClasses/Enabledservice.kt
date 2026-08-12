package com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses

import androidx.annotation.Keep


@Keep
data class Enabledservice(
    val servActivationDate: String,
    var servCode: String,
    val servCreatedAt: String,
    val servId: Int,
    val servModule: String,
    var servName: String,
    val servStateCd: String,
    val servStatus: Int,
    val servUpdatedAt: String,
    val servOrder:Int,
    val servAndroid: Boolean,
    val servSection :Int
) : Comparable<Enabledservice> {
    override fun compareTo(other: Enabledservice): Int {
        if(servOrder==other.servOrder)
        {
            return 0
        }
        else if(servOrder>other.servOrder)
        {
            return 1
        }
        else
        {
            return -1
        }
    }
}
