package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

interface DltVhnTrns {
    fun onDltVahan(vahlogRecordId : Int?, position: Int)
    fun onApplStatusVahan(vahlogApplicationId : String,state_code:String)

}