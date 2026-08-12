package com.nic.mparivahan.VahanServices.VahanMultiService

interface MultiSelectInterface
{
    fun onSelectService(purposeCode : String?, position: Int)
    fun onDeSelectService(purposeCode : String?, position: Int)

}