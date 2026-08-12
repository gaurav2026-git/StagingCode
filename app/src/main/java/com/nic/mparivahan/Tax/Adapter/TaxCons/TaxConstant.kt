package com.nic.mparivahan.Tax.Adapter.TaxCons

import android.content.Context
import android.util.Log
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Tax.Model.TaxCalModleItem

class TaxConstant
{
    companion object
    {
        fun timePeriodlist():ArrayList<Int>
        {
            var list = ArrayList<Int>()
            list.add(1)
            list.add(2)
            list.add(3)
            list.add(4)
            list.add(5)
            list.add(6)
            list.add(7)
            list.add(8)
            list.add(9)
            list.add(10)
            list.add(11)
            list.add(12)
            list.add(13)
            list.add(14)
            list.add(15)
            list.add(16)
            list.add(17)
            list.add(18)
            list.add(19)
            list.add(20)
            list.add(21)
            list.add(22)
            list.add(23)
            list.add(24)
            list.add(25)
            list.add(26)
            list.add(27)
            list.add(28)
            list.add(29)
            list.add(30)
            list.add(31)
            list.add(32)
            list.add(33)
            list.add(34)
            list.add(35)
            list.add(36)
            list.add(37)
            list.add(38)
            list.add(39)
            list.add(40)
            list.add(41)
            list.add(42)
            list.add(43)
            list.add(44)
            list.add(45)
            list.add(46)
            list.add(47)
            list.add(48)
            list.add(49)
            list.add(50)
            list.add(51)
            list.add(52)
            list.add(53)
            list.add(54)
            list.add(55)
            list.add(56)
            list.add(57)
            list.add(58)
            list.add(59)
            list.add(60)



            return list
        }



        fun getPurCode(taxCalModeItem:ArrayList<TaxCalModleItem>):String
        {
            var purCd:String = ""
            var purCode: String? = ""
            var purCodeList:ArrayList<String> = ArrayList<String>()
            if(taxCalModeItem!=null)
            {
                if(taxCalModeItem.size>0)
                {
                    for(item in taxCalModeItem.indices)
                    {
                         purCode = taxCalModeItem.get(item).pur_CD
                        purCodeList.add(purCode.toString().trim())
                    }
                    if(purCodeList.size>1)
                    {
                        purCd = purCodeList.joinToString(",")
                    }
                    else
                    {
                        return purCode.toString()
                    }
                }
            }
            return purCd

        }


        fun getTaxMode(taxCalModeItem:ArrayList<TaxCalModleItem>):String
        {
            Log.e("TaxMode---> ",taxCalModeItem.toString())
            var taxModeString: String? = ""
            var taxPurString: String? = ""

            var taxMode:String = ""
            var taxModeList:ArrayList<String> = ArrayList<String>()
            if(taxCalModeItem!=null)
            {
                if(taxCalModeItem.size>0)
                {
                    for(item in taxCalModeItem.indices)
                    {
                         taxModeString = taxCalModeItem.get(item).tax_MODE
                         taxPurString = taxCalModeItem.get(item).pur_CD

                        taxModeList.add(taxPurString+"-"+taxModeString.toString().trim())
                    }
                    if(taxModeList.size>=1)
                    {
                        taxMode = taxModeList.joinToString(",")
                    }
                    else
                    {
                        return taxModeString.toString()
                    }
                }
            }
            return taxMode

        }



        fun validateTaxMode(taxCalModeItem:ArrayList<TaxCalModleItem>):Boolean
        {
            if(taxCalModeItem!=null)
            {
                Log.e("TaxCheck","1")
                if(taxCalModeItem.size>0)
                {
                    Log.e("TaxCheck","2")

                    for(item in taxCalModeItem.indices)
                    {
                        var taxModeString: String? = taxCalModeItem.get(item).tax_MODE
                        if(taxModeString.equals("0",true)|| taxModeString.equals("Select Tax Mode",true))
                        {
                            return false
                            break
                        }
                    }
                }
            }
            return true

        }


        fun validateTaxPeriod(taxCalModeItem:ArrayList<TaxCalModleItem>):Boolean
        {
            if(taxCalModeItem!=null)
            {
                if(taxCalModeItem.size>0)
                {
                    for(item in taxCalModeItem.indices)
                    {
                        var taxModeString: String? = taxCalModeItem.get(item).tax_MODE
                        var period: Int = taxCalModeItem.get(item).timePeriod
                        if((taxModeString.equals("Y",true) && period > 5) || (taxModeString.equals("M",true) && period > 60) ||(taxModeString.equals("Q",true) && period > 20))
                        {
                            return false
                            break
                        }
                    }
                }
            }
            return true

        }

        fun valTaxPeriodMessage(taxCalModeItem:ArrayList<TaxCalModleItem>,context: Context):String
        {
          var langSession = LanguageKeySession(context)
            if(taxCalModeItem!=null)
            {
                if(taxCalModeItem.size>0)
                {
                    for(item in taxCalModeItem.indices)
                    {
                        var taxModeString: String? = taxCalModeItem.get(item).tax_MODE
                        var period: Int = taxCalModeItem.get(item).timePeriod
                        if(taxModeString.equals("Y",true) && period > 5)
                        {
                            return langSession.getPrefsData(LanguageConstants.YEARLY_VALIDATION, context.getString(R.string.yearly_Validation)).toString()
                            break
                        }
                        else if(taxModeString.equals("M",true) && period > 60)
                        {
                            return langSession.getPrefsData(LanguageConstants.MONTHLY_VALIDATION, context.getString(
                                R.string.monthly_Validation
                            )).toString()
                            break
                        }
                        else if((taxModeString.equals("Q",true) && period > 20))
                        {
                            return langSession.getPrefsData(LanguageConstants.QUATERLY_VALIDATION, context.getString(
                                R.string.quaterly_Validation
                            )).toString()
                            break
                        }
                    }
                }
            }
            return ""
        }
    }
}