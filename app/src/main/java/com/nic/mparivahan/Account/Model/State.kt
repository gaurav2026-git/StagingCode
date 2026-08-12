package com.nic.mparivahan.Account.Model

import androidx.annotation.Keep

@Keep
data class State(
    val name: String,
    val stateCode: String,
    val isSentinal: Boolean,
    val isAndroid: Boolean,
    val isNgmp: Int,
    val isNgec: Boolean = false
) : Comparable<State> {
    override fun compareTo(other: State): Int {
        return name.compareTo(other.name)
    }
}