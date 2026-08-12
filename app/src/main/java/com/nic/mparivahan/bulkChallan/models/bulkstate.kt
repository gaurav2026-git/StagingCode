package com.nic.mparivahan.bulkChallan.models

data class bulkstate(val name: String, val code: String) {
    override fun toString(): String {
        return name
    }
}