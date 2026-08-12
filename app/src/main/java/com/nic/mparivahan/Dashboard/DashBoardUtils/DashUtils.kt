package com.nic.mparivahan.Dashboard.DashBoardUtils

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.Enabledservice
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import java.lang.Double.parseDouble
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.util.*
import java.util.function.Predicate
import java.util.stream.IntStream

class DashUtils {
    companion object {
        const val VALIDATE_DAYS: Int = 800
        private var isPopupShown = false

        fun getdays(date1: Date, date2: Date): Int {
            return try {
                val date1InMs = date1.time
                val date2InMs = date2.time
                var timeDiff: Long = 0
                timeDiff = if (date1InMs > date2InMs) {
                    date1InMs - date2InMs
                } else {
                    date2InMs - date1InMs
                }
                //  Log.e("days-->",daysDiff+"  ");
                (timeDiff / (1000 * 60 * 60 * 24)).toInt()
            } catch (e: Exception) {
                0
            }
        }


        // check the date is valid or not -->
        fun is_ValidDate(d1: String?): Boolean {
            try {
                // Log.e("Validate Date -- 1> ", d1.toString())
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1 = sdf.parse(d1)
                //   Log.e("Date --2 > ", date1.toString())
                return true
            } catch (ex: ParseException) {
                ex.printStackTrace()
                return false
            } catch (ex: java.lang.Exception) {
                ex.printStackTrace()
                return false
            }
        }

        // check expired before and after --

        fun checkExpireBeforeAfter(context: Context, d1: String?, name: String?): String {
            var sessionLanguage = LanguageKeySession(context)

            try {

                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1: Date = sdf.parse(d1)
                if (date1.before(today)) {
                    return name + sessionLanguage.getPrefsData(
                        LanguageConstants.expired_on,
                        "Expired on "
                    ) + " " + d1
                }
                if (date1.after(today)) {
                    if (getdays(d1) > 30) {
                        return ""
                    } else {
                        return name + sessionLanguage.getPrefsData(
                            LanguageConstants.Expring_on,
                            " Expiring on "
                        ) + " " + d1
                    }
                } else {
                    return name + sessionLanguage.getPrefsData(
                        LanguageConstants.expired_on,
                        " Expired on "
                    ) + " " + d1
                }
            } catch (ex: ParseException) {
                ex.printStackTrace()
                return name + sessionLanguage.getPrefsData(
                    LanguageConstants.expired_on,
                    " Expired on "
                ) + " " + d1

            } catch (ex: java.lang.Exception) {
                ex.printStackTrace()
                return name + sessionLanguage.getPrefsData(
                    LanguageConstants.expired_on,
                    " Expired on "
                ) + " " + d1

            }
        }


        fun checkisvalidate(d1: String?): Boolean {
            try {
                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1: Date = sdf.parse(d1)
                if (date1.before(today)) {
                    return true
                }
                if (date1.after(today)) {
                    if (getdays(d1) > 30) {
                        return false
                    } else {
                        return true
                    }
                } else {
                    return true
                }
            } catch (ex: ParseException) {
                ex.printStackTrace()
                return false

            } catch (ex: java.lang.Exception) {
                ex.printStackTrace()
                return false

            }
        }


        fun getdays(d1: String?): Int {
            try {
                val today = Date()
                @SuppressLint("SimpleDateFormat") val sdf = SimpleDateFormat("dd-MMM-yyyy")
                val date1 = sdf.parse(d1)

                val date1InMs = date1.time
                val date2InMs = today.time

                var timeDiff: Long = 0
                timeDiff = if (date1InMs > date2InMs) {
                    date1InMs - date2InMs
                } else {
                    date2InMs - date1InMs
                }
                //  Log.e("days-->",daysDiff+"  ");
                return (timeDiff / (1000 * 60 * 60 * 24)).toInt()


            } catch (ex: ParseException) {
                ex.printStackTrace()
                return 0

            } catch (ex: java.lang.Exception) {
                ex.printStackTrace()
                return 0

            }
        }


        fun getPeriod(date: String, textview: TextView, message: String) {
            // parse the date with a suitable formatter
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                try {

                    val from = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd-MMM-yyyy"))
                    val today = LocalDate.now()
                    var period = Period.between(from, today)


//                println("The difference between " + from.format(DateTimeFormatter.ISO_LOCAL_DATE)
//                        + " and " + today.format(DateTimeFormatter.ISO_LOCAL_DATE) + " is "
//                        + period.getYears() + " years, " + period.getMonths() + " months and "
//                        + period.getDays() + " days")
                    if (period.years > 0) {
                        if (period.months > 0) {
                            textview.text = message

                        } else {
                            textview.text = message

                        }

                    } else if (period.months > 0) {
                        if (period.days > 0) {

                            textview.text = message
                        } else {
                            textview.text = message

                        }

                    } else
                        if (period.days > 0) {
                            textview.text = message

                        } else {

                        }


                } catch (e: Exception) {
                    textview.text = message

                }

            } else {
                textview.text = message
            }
            // get today's date
            // and print it in a human-readable way
        }


        fun is_Null(stringVal: String?): Boolean {
            if (stringVal.equals(null) || stringVal.equals("null")) {
                return true
            } else if (stringVal.equals(" ", true) || stringVal.equals("") || stringVal.equals(
                    "NA",
                    true
                )
            ) {
                return true
            } else if (stringVal.isNullOrEmpty() || stringVal.isNullOrBlank() || stringVal.isBlank() || stringVal.isEmpty()) {
                return true

            } else if (!stringVal.isNotBlank() || !stringVal.isNotEmpty()) {
                return true

            } else {
                return false
            }

        }


        fun hideKeyboard(activity: Activity) {

            try {
                val imm: InputMethodManager =
                    activity.getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
                //Find the currently focused view, so we can grab the correct window token from it.
                var view: View? = activity.getCurrentFocus()
                //If no view currently has focus, create a new one, just so we can grab a window token from it
                if (view == null) {
                    view = View(activity)
                }
                imm.hideSoftInputFromWindow(view.getWindowToken(), 0)
            } catch (e: Exception) {

            }

        }


        fun arrayOff(context: FragmentActivity?): Array<String> {
            var values: Array<String>
            var languageKeySession = LanguageKeySession(context)
            var lang_code = languageKeySession.getlangCode()

            if (lang_code.equals("english", true)) {
                values = arrayOf("Vehicle", "Driving Licence", "Insurance", "PUCC", "Mobile No.")
                return values
            }
            if (lang_code.equals("gujarati", true)) {
                values = arrayOf("વાહન", "ડ્રાઇવિંગ લાયસન્સ", "વીમા", "પીયુસીસી", "મોબાઇલ નંબર")
                return values
            }
            if (lang_code.equals("asamiya", true)) {
                values = arrayOf("বাহন", "ড্ৰাইভিং লাইচেন্স", "বীমা", "পিইউচিচি", "মোবাইল নম্বৰ")
                return values
            }
            if (lang_code.equals("bengali", true)) {
                values = arrayOf("যানবাহন", "চালনার অনুমতিপত্র", "বীমা", "পুক","মোবাইল নম্বর")
                return values
            }
            if (lang_code.equals("hindi", true)) {
                values = arrayOf("वाहन", "ड्राइविंग लाइसेंस", "बीमा", "पीयूसीसी","मोबाइल नंबर")
                return values
            }

            if (lang_code.equals("tamil", true)) {
                values = arrayOf("வாகனம்", "ஓட்டுனர் உரிமம்", "காப்பீடு", "பியுசிசி","கைபேசி எண்")
                return values

            }
            if (lang_code.equals("malayalam", true)) {
                values = arrayOf("വാഹനം", "ഡ്രൈവിംഗ് ലൈസൻസ്", "ഇൻഷുറൻസ്", "പി.യു.സി.സി","മൊബൈൽ നമ്പർ")
                return values
            }
            return arrayOf("Vehicle", "Driving Licence", "Insurance", "PUCC")
        }

        fun containsServCode(list: ArrayList<Enabledservice>, serCode: String?): Boolean {
            return list.stream().filter(Predicate<Enabledservice> { o: Enabledservice ->
                o.servCode.equals(serCode)
            }).findFirst().isPresent()
        }

        fun getIndexServCode(list: ArrayList<Enabledservice>, serCode: String?): Int {
            return IntStream.range(0, list.size)
                .filter { i -> list[i].servCode.equals(serCode, true) }
                .findFirst()
                .orElse(-1)

        }

        // check for version update
        fun checkForUpdate(context: Context): Boolean {
            var userSessionManager = UserSessionManager(context)
            try {
                val num = parseDouble(userSessionManager.getAppVersion())
                if (num > BuildConfig.VERSION_CODE) {
                    return true
                } else {
                    return false
                }
            } catch (e: NumberFormatException) {
                return false
            }
            return false
        }

        // Alert pop up code
        fun checkAndShowPopup(showPopup: () -> Unit) {
            if (!isPopupShown) {
                isPopupShown = true
                showPopup()
            }
        }
    }
}