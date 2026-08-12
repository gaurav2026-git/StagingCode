package com.nic.mparivahan.NexGenCons

import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.selfTest

class NapixCons {
    companion object
    {
        fun getNapix(): String
        {
            return APIController.getInstance().getNapixBase1()
        }

        fun getNapixTokens(): String
        {
            return APIController.getInstance().getNapixBase2()
        }

        fun getNapixVahan(): String
        {
            if(Contstant.Nexgendebug)
            {
                return APIController.getInstance().vahanStg
            }
            else
            {
                return APIController.getInstance().vahanPro
            }
        }


        fun getNapixVahanSelftest(): String
        {
            if(Contstant.Nexgendebug)
            {
                if(selfTest)
                {
                    return "https://staging.parivahan.nic.in/wrapper-stg/apis/"

                }
                else
                {
                    return APIController.getInstance().getVahanPro()
                }
            }
            else
            {
                return APIController.getInstance().vahanPro
            }
        }


        fun getNapixSarth(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().sarthiStg
            } else {
                return APIController.getInstance().sarthiPro
            }
        }

        fun getNexGenMaster(): String {

            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenMasterStg
            } else {
                return APIController.getInstance().nexGenMasterPro
            }
        }

        fun getNexGenAlert(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenAlertStg
            } else {
                return APIController.getInstance().nexGenAlertPro
            }
        }

        fun getNexGenCitizen(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenCitizenStg
            } else {
                return APIController.getInstance().nexGenCitizenPro
            }
        }


        fun getNexGenVirtual(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenVirtualDocStg
            } else {
                return APIController.getInstance().nexGenVirtualDocPro
            }
        }


        fun getNexgenNrapi(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenNrapiStg
            } else {
                return APIController.getInstance().nexGenNrapiPro
            }
        }


        fun getNexgenReport(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenReportStg
            } else {
                return APIController.getInstance().nexGenReportPro
            }
        }

        fun getNexgenTraffic(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenTrafficStg
            } else {
                return APIController.getInstance().nexGenTrafficPro
            }
        }


        fun getNexgenSOS(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenSosStg
            } else {
                return APIController.getInstance().nexGenSosPro
            }
        }


        fun getNexgenAudit(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().nexGenAuditStg
            } else {
                return APIController.getInstance().nexGenAuditPro
            }
        }

        fun getNexgenMonitor(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().nexGenMonitorStg
            }
            else
            {
                return APIController.getInstance().nexGenMonitorPro
            }
        }



        fun getEchallanUrl(): String {
            return if (Contstant.Nexgendebug) {
                APIController.getInstance().echallanStg
            } else {
                APIController.getInstance().echallanPro
            }
        }

        fun getEchallanLogUrl(): String {
            return if (Contstant.Nexgendebug) {
                APIController.getInstance().echallanLogStg
            } else {
                APIController.getInstance().echallanLogStg
            }
        }

        fun getNapixPages(): String {

            if (Contstant.Nexgendebug) {
                return APIController.getInstance().pagesStg

            } else {
                return APIController.getInstance().pagesPro

            }
        }

        fun getNapixReceiptForm(): String {

            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().vahanFormStg

            } else {
                return APIController.getInstance().vahanFormPro

            }
        }


        //get vahan napix appication status-->
        fun getNapixVahanApplStatus(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().vahanApplStatustg
            } else {
                return APIController.getInstance().vahanApplStatuPro
            }
        }


        fun getNapixUser(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().usernameStg
            }
            else
            {
                return APIController.getInstance().usernameProd
            }
        }

        fun getNapixPass(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().passwordStg
            }
            else
            {
                return APIController.getInstance().passwordProd
            }
        }


        fun getPaymentUrl(): String {
            if (Contstant.Nexgendebug) {
                return APIController.getInstance().paymentUrlStg
            } else {
                return APIController.getInstance().paymentUrlProd
            }
        }

        fun getimageViewUrl(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().imageViewStg
            }
            else
            {
                return APIController.getInstance().imageViewProd
            }
        }

        fun getmPariCitizen(): String
        {
            if (Contstant.Nexgendebug)
            {
               return APIController.getInstance().getNexGenCitizenStg()+"service/validateCtzUser"
            }
            else
            {
                return APIController.getInstance().getNexGenCitizenPro()+"service/validateCtzUser"
            }
        }

        fun validCtzUserSignUp(): String {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().getNexGenCitizenStg()+"service/validCtzUser"
            }
            else
            {
                return APIController.getInstance().getNexGenCitizenPro()+"service/validCtzUser"
            }


        }


        //For DPT Notice
        fun getDPTNoticeUrl() : String
        {
            return if (Contstant.Nexgendebug)
            {
                APIController.getInstance().dptNoticeStg
            }
            else
            {
                APIController.getInstance().dptNoticeProd
            }
        }


        fun getPayTax(): String {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().payTaxStg
            }
            else
            {
                return APIController.getInstance().payTaxStg
            }
        }

        fun getSarthiDmsKey(): String
        {
            return APIController.getInstance().sarthiDMSKey()
        }

        fun getsarthiKey(): String
        {
            return APIController.getInstance().sarthiKey()
        }

        fun getLanguageUrl(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().nexGenLanguageStg
            }
            else
            {
                return APIController.getInstance().nexGenLanguagePro
            }
        }

        fun getBannerUrl(): String
        {
            if (Contstant.Nexgendebug)
            {
                return APIController.getInstance().nexGenBannerStg
            }
            else
            {
                return APIController.getInstance().nexGenBannerPro
            }
        }


        fun vahanVersion():String
        {
            if(selfTest)
            {
               return "/v1.0"

            }
            else
            {
                return ""
            }
        }

        fun getEchallanNewUrl(): String {
            return if (Contstant.Nexgendebug) {
                APIController.getInstance().echallanNewStg
            } else {
                APIController.getInstance().echallanNewPro
            }
        }


        //For DPT Notice



    }
}