
package com.nic.mparivahan;


public class APIConstant
{
    private static APIConstant instance;

    static
    {
        System.loadLibrary("cons-arch");
    }

    public static APIConstant getInstance()
    {
        if (instance == null) {
            instance = new APIConstant();
        }
        return instance;
    }

    public native String dropDlTable();
    public native String rcTable();
    public native String dlTable();
    public native String rcShareTable();
    public native String recentSearchTable();
    public native String rcDropShareTable();
    public native String dlDetailsTable();
    public native String rcRecenTable();
    public native String rcQuery();
    public native String rcId();
    public native String getRCList();
    public native String getRecentList();
    public native String dlSelQuery();
    public native String dlDetails();
    public native String dlDetTable();
    public native String rcDetTable();

    public native String setrcDetTable();
    public native String setrcDetTable1();

    public native String rcDetail20();





































}

