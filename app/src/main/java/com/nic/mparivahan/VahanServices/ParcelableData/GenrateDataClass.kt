package com.nic.mparivahan.VahanServices.ParcelableData

import android.os.Parcel
import android.os.Parcelable

data class GenrateDataClass(
    val rc: String,
    val serHashMap: HashMap<String, String>,
    val offCode: String,
    val purCode: String,
    val stateCode: String,
    val chassiNo: String,
    val flag: String
) : Parcelable {

    // Constructor to read data from the Parcel
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readHashMap(String::class.java.classLoader) as HashMap<String, String>,
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    // Writing data to the Parcel
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(rc)
        parcel.writeMap(serHashMap)
        parcel.writeString(offCode)
        parcel.writeString(purCode)
        parcel.writeString(stateCode)
        parcel.writeString(chassiNo)
        parcel.writeString(flag)
    }

    // This is generally 0 unless you need to handle special objects
    override fun describeContents(): Int {
        return 0
    }

    // CREATOR object to regenerate the object from a Parcel
    companion object CREATOR : Parcelable.Creator<GenrateDataClass> {
        override fun createFromParcel(parcel: Parcel): GenrateDataClass {
            return GenrateDataClass(parcel)
        }

        override fun newArray(size: Int): Array<GenrateDataClass?> {
            return arrayOfNulls(size)
        }
    }
}
