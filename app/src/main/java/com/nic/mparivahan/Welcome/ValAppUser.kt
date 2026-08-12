package com.nic.mparivahan.Welcome

import android.content.Context
import com.nic.mparivahan.Conts.AppSigChecker
import com.nic.mparivahan.Conts.Contstant.Companion.selfTest

class ValAppUser
{
    companion object
    {
        fun asc(context: Context)
        {
            try
            {
                AppSigChecker.validSiggnature(context)
            }
            catch (e:Exception)
            {
            }
        }
    }
}