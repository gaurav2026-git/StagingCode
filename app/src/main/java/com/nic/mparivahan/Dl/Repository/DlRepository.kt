package com.nic.mparivahan.Dl.Repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class DlRepository constructor(private val retrofitService: DlService) {

    fun createVirtualDoc(requestBody: RequestBody, currentTime: String) =
        retrofitService.createVirtualDoc(NapixCons.getNexGenVirtual()+"service/createVirtualDocs",requestBody, currentTime)

    fun getDlDetails_new(requestBody: RequestBody, currentTime: String) = retrofitService.getDlDetails_new(NapixCons.getNexgenNrapi()+ APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)

    fun dldetailWithOutDob(requestBody: RequestBody, currentTime: String) =
        retrofitService.dldetailWithOutDob(NapixCons.getNexgenNrapi()+APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)

    fun updateVirtualDoc(requestBody: RequestBody, currentTime: String) =
        retrofitService.updateVirtualDl(NapixCons.getNexGenVirtual()+"service/updateVirtualDocs",requestBody, currentTime)

}