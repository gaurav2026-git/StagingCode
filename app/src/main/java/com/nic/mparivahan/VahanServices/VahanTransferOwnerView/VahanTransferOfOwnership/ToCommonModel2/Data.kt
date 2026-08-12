package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2

import androidx.annotation.Keep


@Keep
data class Data(
    val ownerCatagory: ArrayList<OwnerCatagory>,
    val ownerShipType: ArrayList<OwnerShipType>,
    val relation: ArrayList<Relation>
)