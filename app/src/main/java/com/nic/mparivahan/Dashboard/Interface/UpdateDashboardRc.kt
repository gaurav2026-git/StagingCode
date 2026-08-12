package com.nic.mparivahan.Dashboard.Interface

interface UpdateDashboardRc
{
    fun onUpdateRecycleView(position: Int?)
    fun onUpdateRc(rc:String,position: Int?)
    fun deletRC(id: String?,position:Int)

}