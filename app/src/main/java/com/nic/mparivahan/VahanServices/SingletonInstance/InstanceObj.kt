package com.nic.mparivahan.VahanServices.SingletonInstance

import com.nic.mparivahan.VahanServices.ParcelableData.GenrateDataClass
import com.nic.mparivahan.VahanServices.ParcelableData.TODataClass

class InstanceObj
{
    companion object
    {
        var genrateData:GenrateDataClass? = null
        var genrateDataTo:TODataClass? = null

        fun getGenDataObj(rc_number:String,serviceSelectionHashMap:HashMap<String,String>,off_code:String,stateCode:String,rc_chassi_val:String,flag:String,purPode:String):GenrateDataClass
        {
            genrateData = GenrateDataClass(
                rc = rc_number,
                serHashMap = serviceSelectionHashMap,
                offCode = off_code!!,
                purCode = purPode,
                stateCode = stateCode,
                chassiNo = rc_chassi_val,
                flag = flag)
            return genrateData as GenrateDataClass
        }

        fun getGenDataObjTo(rc_number:String,off_code:String,stateCode:String,rc_chassi_val:String,flag:String,purPode:String,mobile_number:String):TODataClass
        {
            genrateDataTo = TODataClass(
                rc = rc_number,
                offCode = off_code!!,
                purCode = purPode,
                stateCode = stateCode,
                chassiNo = rc_chassi_val,
                flag = flag,mobile_number)
            return genrateDataTo as TODataClass
        }


    }
}