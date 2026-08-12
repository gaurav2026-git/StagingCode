package com.nic.mparivahan.Dashboard.ui

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.navigation.NavigationView
import com.nic.mparivahan.AbtCntctTerms.AboutUs
import com.nic.mparivahan.AbtCntctTerms.ComplaintActivity
import com.nic.mparivahan.Account.AbtCntctTerms.ContactUs
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.View.SignInScreen
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.checkAndroidEmulatorDevice
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.InformationService.InformationalWebView
import com.nic.mparivahan.Language.ChooseLanguagScreen
import com.nic.mparivahan.Language.SettingActivity
import com.nic.mparivahan.NearByPlaces.NearByPlaces
import com.nic.mparivahan.NewDesignActivity.MyDocActivity
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
import com.nic.mparivahan.ProfileDetails.ProfileViews.UserDetails
import com.nic.mparivahan.ProfileDetails.Repository.UserBloodRepository
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodFactory
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodViewModel
import com.nic.mparivahan.PushNoti.NotViews.NotificationView
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Sos.SosHomeScreen
import com.nic.mparivahan.dlservices.widget.CircleImageView
import com.nic.mparivahan.dlservices.utilities.bitmap
import org.json.JSONObject
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

class DashBoard : AppCompatActivity()
{
    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var toolbar: Toolbar
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    lateinit var Sessionmanger: UserSessionManager
    lateinit var btnShowBottomSheet: Button
    private lateinit var virtual_doc: LinearLayout
    private lateinit var home_layout: LinearLayout
    private lateinit var ll_payment_bottom: LinearLayout
    private lateinit var ll_setting: LinearLayout
    lateinit var virtual_rc: ImageView
    lateinit var databaseHelper: DatabaseHelper
    private lateinit var sos: LinearLayout
    private lateinit var notification: LinearLayout
    private lateinit var help: LinearLayout
    lateinit var mUserBloodViewModel: UserBloodViewModel
    lateinit var mUserService : UserBloodDetails
    private lateinit var userProfileImg : CircleImageView
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    var d: Dialog? = null
    lateinit var mobile_number: TextView
    private lateinit var langSession: LanguageKeySession

    private lateinit var txt_home: TextView
    private lateinit var txt_profile: TextView
    private lateinit var txt_near_by: TextView
    private lateinit var text_setting: TextView
    private lateinit var text_help: TextView


    override fun onResume()
    {
        super.onResume()
        try
        {
            if(CheckConnection.checkForInternet(this))
            {
                NaxpToKenService.NapixToken(this)
            }
        }
        catch (e:Exception)
        {
            e.printStackTrace()
        }
        if (Sessionmanger.getName().toString() != null)
        {
            mobile_number.setText(Sessionmanger.getName().toString())
        }
        if(!DashUtils.is_Null(Sessionmanger.getProfileImg()) && Sessionmanger.getProfileImg() != "0")
        {
            setProfileImage()
        }
        else
        {

        }
    }

    override fun onPause()
    {
        super.onPause()
        if(d!=null)
        {
            if(d!!.isShowing)
                d!!.dismiss()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        Contstant.forScreenCapture(this)
        setContentView(R.layout.activity_dash_board)
        checkAndroidEmulatorDevice(this)
        Sessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this@DashBoard)
        toolbar = findViewById(R.id.toolbar)
        virtual_doc = findViewById(R.id.virtual_doc)
        home_layout = findViewById(R.id.home_layout)
        bottomSheetText()
        ll_payment_bottom = findViewById(R.id.ll_payment_bottom)
        ll_setting = findViewById(R.id.ll_setting)
        virtual_rc =  findViewById(R.id.v_rc)
        sos = findViewById(R.id.sos)
        notification = findViewById(R.id.notification)
        help = findViewById(R.id.help)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        mUserService = UserBloodDetails.getInstance(this@DashBoard)
        retrofitService = SignService.getInstance(this@DashBoard)
        viewModel = ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(SignInViewModel::class.java)
        setSupportActionBar(toolbar)

      /*  var intent = Intent(this, VahanValidateUpdateMobileActivityFAKE::class.java)
        startActivity(intent)
        finishAffinity()
*/
        if(CheckConnection.checkForInternet(this))
        {
            try
            {
                var validateTimer =  ApiCallingTimer(this)
                val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
                val date = Date()
                var TodayDate = dateFormat.format(date)
                if(!TodayDate.equals(validateTimer.getDeviceTimer()))
                {

                }

            }
            catch (e:Exception)
            {

            }
        }

        mUserBloodViewModel =
                ViewModelProvider(this, UserBloodFactory(UserBloodRepository(mUserService))).get(
                        UserBloodViewModel::class.java)
        var tv_version = findViewById<View>(R.id.tv_version) as TextView
        if(Contstant.Nexgendebug)
        {
            tv_version.text = getString(R.string.app_version)+"-Test-26-03-2024"
        }
        else
        {
            tv_version.text = getString(R.string.app_version)
        }

        navigationView = findViewById<View>(R.id.nav_view) as NavigationView
        drawerLayout = findViewById(R.id.drawer_layout)
        val navController = findNavController(R.id.nav_host_fragment)
        val menu: Menu = navigationView.menu
        val nav_profile: MenuItem = menu.findItem(R.id.nav_profile)
        val nav_ts: MenuItem = menu.findItem(R.id.nav_ts)
        val nav_docs: MenuItem = menu.findItem(R.id.nav_docs)
        val virtual_docs: MenuItem = menu.findItem(R.id.virtual_docs)
        val nav_near: MenuItem = menu.findItem(R.id.nav_near)
        val nav_help: MenuItem = menu.findItem(R.id.nav_help)
        val nav_share: MenuItem = menu.findItem(R.id.nav_share)
        val nav_about: MenuItem = menu.findItem(R.id.nav_about)
        val setting: MenuItem = menu.findItem(R.id.setting)
        val nav_logout: MenuItem = menu.findItem(R.id.nav_logout)
        val nav_language:MenuItem = menu.findItem(R.id.language)
        val privacyPolicy:MenuItem = menu.findItem(R.id.privacy_policy)


        nav_profile.title = langSession.getPrefsData(LanguageConstants.my_profile, "My Profile")
        nav_ts.title = langSession.getPrefsData(LanguageConstants.LABEL_TRA, getString(R.string.transport_service))
        nav_docs.title = langSession.getPrefsData(LanguageConstants.txt_md, getString(R.string.txt_md))
        virtual_docs.title = langSession.getPrefsData(LanguageConstants.LABEL_VIRTUAL_DOUMENTS, getString(R.string.virtual_documents))
        nav_near.title = langSession.getPrefsData(LanguageConstants.near_by, getString(R.string.near_by))
        nav_help.title = langSession.getPrefsData(LanguageConstants.LABEL_HELP_SUPPORT, getString(R.string.menu_help))
        nav_share.title = langSession.getPrefsData(LanguageConstants.LABEL_SHARE, getString(R.string.menu_share))
        nav_about.title = langSession.getPrefsData(LanguageConstants.LABEL_ABOUT_US, getString(R.string.about))
        setting.title = langSession.getPrefsData(LanguageConstants.LABEL_SETTING, getString(R.string.settings))
        privacyPolicy.title = langSession.getPrefsData(LanguageConstants.privacy, getString(R.string.privacy))
        nav_logout.title = langSession.getPrefsData(LanguageConstants.log_out, getString(R.string.log_out))
        nav_language.title = langSession.getPrefsData(LanguageConstants.language, "Language")
        appBarConfiguration = AppBarConfiguration(
                setOf(
                        R.id.nav_home,
                        R.id.nav_profile,
                        R.id.nav_ts,
                        R.id.nav_docs,
                        R.id.virtual_docs,
                        R.id.nav_near,
                        R.id.nav_help,
                        R.id.nav_share,
                        R.id.nav_about,
                        R.id.language,
                        R.id.setting,
                        R.id.privacy_policy,
                        R.id.nav_logout
                ), drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navigationView.setupWithNavController(navController)
        toolbar.setNavigationIcon(R.drawable.side_menu)
        val drawable = ContextCompat.getDrawable(applicationContext, R.drawable.mvvm_alarm)
        toolbar.overflowIcon = drawable
        databaseHelper = DatabaseHelper.getInstance(this)

        val headerView: View = navigationView.getHeaderView(0)
        val navUsername: TextView = headerView.findViewById(R.id.full_name) as TextView
         mobile_number = headerView.findViewById(R.id.mobile_number) as TextView
        userProfileImg = headerView.findViewById(R.id.imageView)

        applicationContext?.let {
            mUserBloodViewModel.fetchProfileImgResponse.observe(this, {
                try {

                    if (it.statusCode.equals("CTZN001", true))
                    {
                        try
                        {
                            var validateTimer =  ApiCallingTimer(this)
                            val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
                            val date = Date()
                            var TodayDate = dateFormat.format(date)
                            validateTimer.saveImagerTimer(TodayDate)

                        }
                        catch (e:Exception)
                        {

                        }
                        Sessionmanger.saveProfileImg(it.ctzImage)
                        setProfileImage()
                    }else{
                        setProfileImage()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            })
        }

        applicationContext?.let {
            mUserBloodViewModel.errorFetchProfileImgResponse.observe(this, {
                setProfileImage()
            })
        }

        if (Sessionmanger.isloggin()) {
            if (Sessionmanger.getMobileNo().toString() != null) {
                navUsername.setText("+91 " + Sessionmanger.getMobileNo().toString())
            }

            if (Sessionmanger.getName().toString() != null)
            {
                mobile_number.setText(Sessionmanger.getName().toString())
            }
        }

        sos.setOnClickListener(View.OnClickListener {

            if(CheckConnection.checkForInternet(this))
            {
                if (Sessionmanger.isloggin())
                {
                    val intent = Intent(this, SosHomeScreen::class.java)
                    startActivity(intent)
                }
            }
            else
            {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        })

        notification.setOnClickListener(View.OnClickListener
        {

            if(CheckConnection.checkForInternet(this))
            {
                if (Sessionmanger.isloggin())
                {
                    val intent = Intent(this, NotificationView::class.java)
                    startActivity(intent)
                }
            }
            else
            {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()

            }
        })


        home_layout.setOnClickListener(View.OnClickListener
        {

            var intent = Intent(this, DashBoard::class.java)
            var session = PaggingSession(this)
            session.savePage(0)
            startActivity(intent)
            finishAffinity()

        })

        ll_setting.setOnClickListener {
            startActivity(Intent(this, SettingActivity::class.java))
        }


        help.setOnClickListener {

            startActivity(Intent(this, ComplaintActivity::class.java))
        }

        navigationView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.nav_logout -> {

                    if(CheckConnection.checkForInternet(this))
                    {
                        if (Sessionmanger.isloggin())
                        {
                            pDialog.show()
                            userlogout(Sessionmanger.getID(),Sessionmanger.getMobileNo(),Sessionmanger.getCitizMpinStatus())
                        }
                    }
                    else
                    {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()

                    }
                    true
                }
                R.id.nav_docs ->
                {
                    var intent = Intent(this, MyDocActivity::class.java)
                    startActivity(intent)
                    true
                }

                R.id.nav_profile -> {

                    if(CheckConnection.checkForInternet(this))
                    {
                        if (Sessionmanger.isloggin())
                        {
                            drawerLayout.closeDrawers()
                            var intent = Intent(this, UserDetails::class.java)
                            startActivity(intent)
                        }

                    }
                    else
                    {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()

                    }

                    true
                }

                R.id.virtual_docs -> {

                    drawerLayout.closeDrawers()
                    var intent = Intent(this, VirtualDocScreen::class.java)
                    startActivity(intent)

                    true
                }


                R.id.nav_help -> {
                    drawerLayout.closeDrawers()
                    var intent = Intent(this, ContactUs::class.java)
                    startActivity(intent)

                    true
                }

                R.id.nav_about -> {
                    drawerLayout.closeDrawers()

                    if(CheckConnection.checkForInternet(this))
                    {
                        var intent = Intent(this, AboutUs::class.java)
                        startActivity(intent)
                    }
                    else
                    {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()

                    }


                    true
                }


                R.id.privacy_policy -> {
                    drawerLayout.closeDrawers()
                    if(CheckConnection.checkForInternet(this))
                    {

                        var url = NapixCons.getNapixPages() +"english" + "/mparivahan-info-privacy-policy.html"
                        var intent = Intent(this, InformationalWebView::class.java)
                        intent.putExtra("URL", url)
                        intent.putExtra("title", langSession.getPrefsData(LanguageConstants.privacy, getString(R.string.privacy)))
                        startActivity(intent)
                    }
                    else
                    {
                        Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_LONG
                        ).show()

                    }


                    true
                }



                R.id.nav_near -> {
                    drawerLayout.closeDrawers()
                    var intent = Intent(this, NearByPlaces::class.java)
                    startActivity(intent)
                    true
                }


                R.id.language -> {
                    drawerLayout.closeDrawers()
                    val chooseLanguagScreen  = Intent(this, ChooseLanguagScreen::class.java)
                    startActivity(chooseLanguagScreen)
                    true
                }

                R.id.nav_ts -> {
                    // drawerLayout.closeDrawers()
                    var intent = Intent(this, DashBoard::class.java)
                    var session = PaggingSession(this)
                    session.savePage(1)
                    startActivity(intent)
                    finishAffinity()
                    true
                }
                R.id.setting -> {
                    if (Sessionmanger.isloggin())
                    {
                        drawerLayout.closeDrawers()
                        var intent = Intent(this, SettingActivity::class.java)
                        startActivity(intent)
                    }
                    true
                }



                R.id.nav_share -> {
                    try {
                        drawerLayout.closeDrawers()

                        val sendIntent = Intent()
                        sendIntent.action = Intent.ACTION_SEND
                        sendIntent.putExtra(
                                Intent.EXTRA_TEXT,
                                "This app empowers citizen with instant access to various information, services and utilities related to the Transport Sector, Download mParivahan app at: https://play.google.com/store/apps/details?id=" + "com.nic.mparivahan"
                        )
                        sendIntent.type = "text/plain"
                        startActivity(sendIntent)
                    } catch (e: Exception) {
                    }
                    true
                }


                else -> false
            }
        }


        virtual_doc.setOnClickListener(View.OnClickListener {
            var intent = Intent(this, UserDetails::class.java)
            startActivity(intent)
        })


//near by -- >
        ll_payment_bottom.setOnClickListener(View.OnClickListener
        {
            var intent = Intent(this, NearByPlaces::class.java)
            startActivity(intent)

          //  var bottomSheet = BottomSheetDialog2()
          //  bottomSheet.show(supportFragmentManager, "ModalBottomSheet")
        })


        // for logout the app --
        viewModel. userLogoutSuccessModel.observe(this, Observer {
            try
            {
                pDialog.dismiss()

                if(it.statusCode.equals("CTZN001",true))
                {

                    pop_up_msg(this, langSession.getPrefsData(
                        LanguageConstants.logout_success,
                        "You have been Successfully Logout"
                    ))

                 //   Sessionmanger.logoutUser()
                 //   val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
                 //   helper.deleteCreateDocTable()
                 //   helper.close()
                    var intent = Intent(this, SignInScreen::class.java)
                    startActivity(intent)
                    finish()

                    try
                    {
                        NaxpToKenService.NapixToken(this)

                    }
                    catch (e:Exception)
                    {
                        e.printStackTrace()
                    }


                }
                else
                {
                    pop_up_msg(this, langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            "Unable to Logout, Please try after some time"
                        ))


                }

            }
            catch (e:Exception)
            {
                    pop_up_msg(this, langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            "Unable to Logout, Please try after some time"
                        ))


            }


        })

        viewModel. userLogoutErrorModel.observe(this, Observer {
            pDialog.dismiss()

            Log.e("Logout Error",it.toString())
                    pop_up_msg(this, langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            "Unable to Logout, Please try after some time"
                        ))


        })
    }

    private fun bottomSheetText() {
        txt_home = findViewById(R.id.txt_home)
        txt_profile = findViewById(R.id.txt_profile)
        text_setting = findViewById(R.id.text_setting)
        text_help = findViewById(R.id.text_help)
        txt_near_by = findViewById(R.id.txt_near_by)
        txt_home.text = langSession.getPrefsData(
            LanguageConstants.LABEL_HOME, getString(R.string.home)
        )

        txt_profile.text = langSession.getPrefsData(
            LanguageConstants.my_profile,
            "My Profile"
        )
        txt_near_by.text = langSession.getPrefsData(
            LanguageConstants.LABEL_NEAR_BY,
            "Near By"
        )
        text_setting.text = langSession.getPrefsData(
            LanguageConstants.LABEL_SETTING,
            "Settings"
        )
        text_help.text = langSession.getPrefsData(
            LanguageConstants.help,
            "Help"
        )

    }

    fun pop_up_msg(context: Context, message: String?) {
        d = Dialog(context)
        d!!.setContentView(R.layout.msg_dialog)
        d!!.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d!!.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d!!.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d!!.findViewById(R.id.tv_title) as TextView
        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        txt_dialog.text = message

        ok_button.setOnClickListener { d!!.dismiss() }
        d!!.show()
    }
    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    private fun fetchProfileImgFromServer() {
        try
        {

            if(CheckConnection.checkForInternet(this))
            {

                //need the code to be  --live
                if(!DashUtils.is_Null(Sessionmanger.getProfileImg()) && Sessionmanger.getProfileImg() != "0")
                {
                    Log.e("Image--123","not null")
                }
                else
                {
                    mUserBloodViewModel.fetchProfileImg(Sessionmanger.getID().toLong(),Sessionmanger.getCitizMpinStatus())
                }
            }
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }
    }

    private fun setProfileImage()
    {
        if (Sessionmanger.getProfileImg().isNotEmpty() && Sessionmanger.getProfileImg() != "0")
        {
            val imageBt = bitmap(Sessionmanger.getProfileImg())
            if (imageBt != null)
            {
                userProfileImg.setImageBitmap(imageBt)
            }
        }
        else
        {
            userProfileImg.setImageResource(R.drawable.avtar)
        }
    }

    fun start(context: Context) {
        val starter = Intent(context, DashBoard::class.java)
        starter.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        context.startActivity(starter)
    }



    private fun userlogout(ctzRecordId: String, ctzMobileNo: String,ctzMpinStatus:Boolean){
        try {
            val obj = JSONObject()
            obj.put("ctzRecordId", ctzRecordId.toLong())
            obj.put("ctzMobile", ctzMobileNo)
            obj.put("ctzMpinStatus", ctzMpinStatus)
            val objec = JSONObject()
            objec.put("mparCitizenUser",obj)
            viewModel.getUserLogout(objec)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }


}