package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

interface DltChllnTransaction {
    fun onDltRecord(recordId : Long?, position: Int)
}