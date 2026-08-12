package com.nic.mparivahan.Conts

import com.nic.mparivahan.APIController
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView.DataOpt.DataOperations

class ObjectManager(var dataOpertaion: DataOperations)
{
    fun processFun(dataString:String):HashMap<String,String>
    {
        val map = HashMap<String,String>()
        try
        {
            dataOpertaion.saveData(dataString)
            val retrievedData: String = dataOpertaion.retrieveData().toString()
            map.put(APIController.getInstance().const,retrievedData)
            return  map
        }
        catch (e:Exception)
        {
            return  map
        }
    }

}