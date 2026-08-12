package com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel

import android.util.Log
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView.DataOpt.DataOperations


class DataManager
{
    companion object
    {
        init
        {
            System.loadLibrary("system-arch")
        }
    }

    private var dataOperations: DataOperations? = null
    fun DataManager(dataOperations: DataOperations)
    {
       this.dataOperations = dataOperations
    }

    fun process(data:String)
    {
        dataOperations?.saveData(data)
        var aa555:String? = dataOperations?.retrieveData()
    }

}