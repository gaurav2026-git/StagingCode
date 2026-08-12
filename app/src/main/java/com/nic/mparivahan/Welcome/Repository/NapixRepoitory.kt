package com.nic.mparivahan.Welcome.Repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.SecNapix
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.VersionService
import okhttp3.RequestBody

class NapixRepoitory constructor(private val retrofitService: NapixService)
{
    fun getToken(grant_type: String, scope: String) = retrofitService.getToken(grant_type, scope, SecNapix.decryptWithAES(NapixCons.getNapixUser()).get("KEY").toString(),SecNapix.decryptWithAES(NapixCons.getNapixPass()).get("KEY").toString())


    fun getChallNapix(grant_type: String, scope: String) = retrofitService.getChallNapix(grant_type, scope, APIController.getInstance().NChallanGrant(),APIController.getInstance().NChallanScope())


    fun getSarNapix(grant_type : String, scope: String) = retrofitService.getSarathiToken(
        grant_type,
        scope,
        APIController.getInstance().GetSarClientId(),
        APIController.getInstance().GetSarClientSecret()
    )

}



