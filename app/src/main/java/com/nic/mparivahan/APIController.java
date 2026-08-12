
package com.nic.mparivahan;


public class APIController
{
    private static APIController instance;

    static
    {
        System.loadLibrary("system-arch");
    }

    public static APIController getInstance()
    {
        if (instance == null) {
            instance = new APIController();
        }
        return instance;
    }


    public native String getVahanStg();
    public native String getVahanPro();
    public native String getNexGenMasterStg();
    public native String getNexGenMasterPro();
    public native String getNexGenAlertStg();
    public native String getNexGenAlertPro();
    public native String getNexGenCitizenStg();
    public native String getNexGenCitizenPro();
    public native String getNexGenVirtualDocStg();
    public native String getNexGenVirtualDocPro();
    public native String getNexGenNrapiStg();
    public native String getNexGenNrapiPro();
    public native String getNexGenReportStg();
    public native String getNexGenReportPro();
    public native String getNexGenTrafficStg();
    public native String getNexGenTrafficPro();
    public native String getNexGenSosStg();
    public native String getNexGenSosPro();
    public native String getNexGenAuditStg();
    public native String getNexGenAuditPro();
    public native String getSarthiStg();
    public native String getSarthiPro();
    public native String getEchallanStg() ;
    public native String getEchallanPro() ;
    public native String getEchallanLogStg() ;

    public native String getPagesStg();
    public native String getPagesPro();

    public native String getVahanFormStg();
    public native String getVahanFormPro();

    public native String getVahanApplStatustg();
    public native String getVahanApplStatuPro();
    public native String getAuth();

    public native String getUsernameProd();
    public native String getPasswordProd();

    public native String getUsernameStg();
    public native String getPasswordStg();
    public native String getEchallanLogProd();
    public native String getPaymentUrlStg();
    public native String getImageViewStg();
    public native String getPaymentUrlProd();
    public native String getImageViewProd();
    public native String getNapixKeyUser();

    //For DPTNotice
    public native String getDPTNoticeStg();
    public native String getPayTaxStg();

    public native String getNapixBase1();
    public native String getNapixBase2();
    public native String echallanPaymentStg();
    public native String echallanPaymentPro();
    public native String sarthiDMSUrl();
    public native String sarthiDMSKey();
    public native String getNexGenLanguageStg();
    public native String getNexGenLanguagePro();
    public native String sarthiKey();
    public native String getNexGenMonitorStg();
    public native String getNexGenMonitorPro();

    public native String getNexGenBannerStg();
    public native String getNexGenBannerPro();
 //   public native String getNexGenKeys(String keys);
     public native String getResUrl(String keys);
     public native String getPayment();
     public native String getH();
     public native String getConst();

    public native String getSigToken();


    public native String AD9903();
    public native String DLD0034();
    public native String DL0023();
    public native String DOB002();
    public native String MN0012();
    public native String NPU();
    public native String NPK();
    public native String PermitKey();
    public native String EcQr001();
    public native String MParivahanDB();
    public native String NChallanGrant();
    public native String NChallanScope();
    public native String ek1824();

    public native String UserLogin();
    public native String SendSmsAlert();
    public native String VerifySMSOtp();

    public native String ReSendSMSAlerts();

    public native String ValidateRC();

    public native String GetLicenceDetails();

    public native String VirtualRC();

    public native String GetSearchDocDetails();


    public native String GetSarClientId();
    public native String GetSarClientSecret();

    public native String getDPTNoticeProd();

    public native String getEchallanNewPro() ;
    public native String getEchallanNewStg();
}

