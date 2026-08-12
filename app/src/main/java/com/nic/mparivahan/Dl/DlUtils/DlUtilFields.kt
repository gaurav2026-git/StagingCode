package com.nic.mparivahan.Dl.DlUtils

import android.content.Context
import android.graphics.Color
import android.util.Log
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlUtilFields {

    companion object {
        fun getRequestParam(dl: String, dob: String): JSONObject {
            val json = JSONObject()
            json.put("dlno", dl.trim())
            json.put("dob", dob)
            val dlObj = JSONObject()
            dlObj.put("dlRequest", json)
            return dlObj
        }

        fun getRequestParamV1(dl: String?, dob: String?,context: Context,did:String,mid:String): JSONObject {
            val dlObj = JSONObject()
            var session= UserSessionManager(context)

            try {
                if (dob.isNullOrEmpty())
                {
                    val json = JSONObject()
                    json.put("dlno", dl?.trim())
                    dlObj.put("dlReq", json)
                    dlObj.put("recordId",session.getID().toLong())
                    dlObj.put("did",did)
                    dlObj.put("mid",mid)
                    dlObj.put("tid",session.getCitizenToken())

                    return dlObj


                }
                else
                {
                    val json = JSONObject()
                    json.put("dlno", dl?.trim())
                    json.put("dob", dob)
                    dlObj.put("dlReq", json)
                    dlObj.put("recordId",session.getID().toLong())
                    dlObj.put("did",did)
                    dlObj.put("mid",mid)
                    dlObj.put("tid",session.getCitizenToken())


                    return dlObj

                }
            } catch (e: Exception) {
                e.printStackTrace()
                return dlObj

            }

        }


        fun isDateValid(dateToValidate: String?, dateFromat: String?): Boolean {
            if (dateToValidate == null) {
                return false
            }
            val sdf = SimpleDateFormat(dateFromat)
            sdf.isLenient = false
            try { //if not valid, it will throw ParseException
                val date = sdf.parse(dateToValidate)
                println(date)
            } catch (e: ParseException) {
                e.printStackTrace()
                return false
            }
            return true
        }

        fun getRequestCreateVirtualDoc(
            citizenId: String,
            docnumber: String,
            doc: String,device_id:String,mobile_no:String,tid:String
        ): JSONObject {
            val json = JSONObject()
            json.put("docCtzId", citizenId.toLong())
            json.put("docNumber", docnumber.trim())
            json.put("docType", "DL")
            json.put("docDob", doc)

            val rcObj = JSONObject()
            rcObj.put("mparCitizenDoc", json)
            rcObj.put("did", device_id)
            rcObj.put("mid", mobile_no)
            rcObj.put("tid", tid)
            return rcObj
        }


        fun getMasking(masking: String?): String? {
            var outputStr = ""
            try {
                val tocken = StringTokenizer(masking)
                while (tocken.hasMoreTokens()) {
                    val chars = tocken.nextToken().split("".toRegex()).toTypedArray()
                    for (i in chars.indices) {
                        outputStr = if (i % 2 == 0) {
                            outputStr + chars[i]
                        } else {
                            "$outputStr*"
                        }
                    }
                    outputStr = "$outputStr  "
                }
            } catch (e: java.lang.Exception) {
                return "--"
            }
            return outputStr
        }

        fun getDlUpdateRequest(docId: String, docType: String, docDob: String,did:String,mdid:String,tid:String) : JSONObject {
            val topObj = JSONObject()
            try {
                val valueObj = JSONObject()
                valueObj.put("docId", docId.toLong())
                valueObj.put("docType", docType)
                valueObj.put("docDob", docDob)
                topObj.put("mparCitizenDoc", valueObj)
                topObj.put("did", did)
                topObj.put("mid", mdid)
                topObj.put("tid", tid)
                return topObj
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }

            return topObj
        }


        fun isDlStatus(statusValue:String,statsTexView:TextView,context: Context)
        {
            if (statusValue == "A" || statusValue == "Active" || statusValue == "ACTIVE" )
            {
                statsTexView.text = "Active"
                statsTexView.setTextColor(Color.GREEN)
                }
            else if (statusValue == "V" || statusValue == "Valid" || statusValue == "VALID" )
            {
                statsTexView.text = "Active"
                statsTexView.setTextColor(Color.GREEN)
                }
                else if (statusValue == "S" || statusValue == "Suspended" || statusValue == "SUSPENDED")
                {
                    statsTexView.text = "Suspended"
                    statsTexView.setTextColor(ContextCompat.getColor(context, R.color.danger))
                }
                else if (statusValue == "C" || statusValue == "Cancelled" || statusValue == "CANCELLED")
                {
                    statsTexView.text = "Cancelled"
                    statsTexView.setTextColor(ContextCompat.getColor(context, R.color.danger))
                } else if (statusValue == "B" || statusValue == "Blocked" || statusValue == "BLOCKED")
                {
                    statsTexView.text = "Blocked"
                    statsTexView.setTextColor(ContextCompat.getColor(context, R.color.danger))
                } else if (statusValue == "R" || statusValue == "Rejected" || statusValue == "REJECTED")

                {
                    statsTexView.text = "Rejected"
                    statsTexView.setTextColor(ContextCompat.getColor(context, R.color.danger))
                }
                else
                {
                    statsTexView.text = "NA"
                    statsTexView.setTextColor(Color.GREEN)
                }
            }
    }


    }


