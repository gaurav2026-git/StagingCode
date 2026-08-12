package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel

data class SellerRequest(
    val buyerDto: BuyerDto?,
    val sellerDto: SellerDto?,
    val sellerOrBuyer: String?
)