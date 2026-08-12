package com.nic.mparivahan.DLServicesAuth.Model.Eligible

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName
import java.io.Serializable


@Keep

class DLEligibleMasterData :Serializable{

    @Keep

    class EligibleDLSerList:Serializable {

        //for dublicate
        @SerializedName("513")
        var _513: String? = null
        //renewal
        @SerializedName("514")
        var _514: String? = null
        //change of address
        @SerializedName("515")
        var _515: String? = null
        //REPLACEMENT OF DL
        @SerializedName("516")
        var _516: String? = null
        //DL EXTRACT
        @SerializedName("523")
        var _523: String? = null

        @SerializedName("525")
        var _525: String? = null

        @SerializedName("537")
        var _537: String? = null

        @SerializedName("524")
        var _524: String? = null

        @SerializedName("548")
        var _548: String? = null

        @SerializedName("526")
        var _526: String? = null

        @SerializedName("528")
        var _528: String? = null

    }
    @Keep

    class MCWG:Serializable {
        var psvBadgeElg: String? = null
        var covabbrv: String? = null
        var olaName: String? = null
        var dcIssuedt: String? = null
        var dcCovStatus: String? = null
        var dcIssRtocode: String? = null
        var vecatg: String? = null
        var covIssueAuthCode: String? = null
        var covdesc: String? = null
        var dcCovcd: String? = null
    }
    @Keep

    class LMV :Serializable{
        var psvBadgeElg: String? = null
        var covabbrv: String? = null
        var olaName: String? = null
        var dcIssuedt: String? = null
        var dcCovStatus: String? = null
        var dcIssRtocode: String? = null
        var vecatg: String? = null
        var covIssueAuthCode: String? = null
        var covdesc: String? = null
        var dcCovcd: String? = null
    }
    @Keep

    class DLCOVList:Serializable {
        var mCWG: MCWG? = null


        var lMV: LMV? = null
    }

    @Keep

    class Result :Serializable {
        var relationType: String? = null
        var dlSeqno: String? = null
        var dlDispatchStatus: String? = null
        var dlRemarks: String? = null
        var dlRecGenesis: String? = null
        var dlNtValdfrDt: String? = null
        var applFullName: String? = null
        var haz_issueinstt_code = 0
        var apdPermPin = 0
        var dlEndorsetime: String? = null
        var bloodGroup: String? = null
        var eligibleDLSerList: EligibleDLSerList? = null
        var dlEndorseAuth: String? = null
        var dlStatus: String? = null
        var dlIssueauth: String? = null
        var bioId: String? = null
        var apdTempAdd2: String? = null
        var apdTempAdd3: String? = null
        var apdTempAdd1: String? = null
        var apdTempPin = 0
        var applEmpCatg = 0
        var dlLatestTrcode = 0
        var dlEndorsedt: String? = null
        var dlno: String? = null
        var apdPermAdd3: String? = null
        var dlIssuedt: String? = null
        var apdPermAdd2: String? = null
        var apdPermAdd1: String? = null
        var relFirstName: String? = null
        var apdNaturalName: String? = null
        var relLastName: String? = null
        var bioorgdonor: String? = null
        var dlPrintStatus: String? = null
        var applFirstName: String? = null
        var applLastName: String? = null
        var applQualName: String? = null
        var biocitizen: String? = null
        var dlNtValdtoDt: String? = null
        var AllowIDPfromIndEmb : String? = null
        var dLCOVList: DLCOVList? = null
    }
    @Keep

    class DlservicesValidationdto:Serializable {
        var Msg: String? = null
        var status_code: String? = null
        var status_desc: String? = null

        var Result: List<Result>? = null

        var ReqStatus: String? = null
    }
    @Keep

    class Root :Serializable {

        var responseBody: String? = null
        var param: String? = null
        var dlservicesValidationdto: DlservicesValidationdto? = null

    }


}