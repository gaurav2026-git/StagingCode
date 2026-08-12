package com.nic.mparivahan.RC.RcInterface

interface ReceivedRcInterface
{
    fun onUpdateRecivedRc(rc: String?,position:Int)
    fun onDeletListnerReceivedRc(shared_id: String?,position:Int)


}