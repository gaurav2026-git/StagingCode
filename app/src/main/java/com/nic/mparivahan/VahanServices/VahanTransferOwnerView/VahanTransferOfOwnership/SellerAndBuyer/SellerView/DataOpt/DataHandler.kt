package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView.DataOpt

open class DataHandler:DataOperations
{
    companion object
    {
        init
        {
            System.loadLibrary("system-arch")
        }
    }
    private var storedData: String? = null
    external fun getPayment(): String
    external fun getResUrl(keys: String?): String?
    override fun saveData(data: String?)
    {
        storedData = getResUrl(data)+getPayment()
    }
    override fun retrieveData(): String?
    {
        return storedData
    }
}