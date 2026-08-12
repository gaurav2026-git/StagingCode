package com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle

import androidx.annotation.Keep
import java.io.Serializable

@Keep

data class DuplicateFitessDraft(
    val appl_no: String,
    val fir_dt: String,
    val fir_no: String,
    val off_cd: Int,
    val op_dt: String,
    val police_station: String,
    val pur_cd: Int,
    val reason: String,
    val regn_no: String,
    val state_cd: String
): Serializable