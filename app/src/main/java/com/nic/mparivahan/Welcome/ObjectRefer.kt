package com.nic.mparivahan.Welcome

import com.nic.mparivahan.Conts.ObjectHandling
import com.nic.mparivahan.Conts.ObjectManager
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerView.DataOpt.DataOperations

class ObjectRefer(val valString: String)
{
    fun getValidateParam():HashMap<String,String>
    {
       var dataOperations:DataOperations =  ObjectHandling()
       var objectManager: ObjectManager = ObjectManager(dataOperations)
       return objectManager.processFun(valString)
    }

}