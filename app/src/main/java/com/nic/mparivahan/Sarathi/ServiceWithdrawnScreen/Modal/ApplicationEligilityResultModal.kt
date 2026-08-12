package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class ApplicationEligilityResultModal(

    @field:SerializedName("Relation Type")
    val relationType: String = "",

    @field:SerializedName("Relative First Name")
    val relativeFName: String = "",

    @field:SerializedName("First Name")
    val fName: String = "",

    @field:SerializedName("Middle Name")
    val MName: String = "",

    @field:SerializedName("Last Name")
    val LName: String = "",

    @field:SerializedName("Relative Last Name")
    val relativeLName: String = "",

    @field:SerializedName("Relative Middle Name")
    val relativeMName: String = "",

    @field:SerializedName("Mobile No")
    val mobileNo: String = "",

    @field:SerializedName("error_msg")
    val errorMsg: String = "",
)
