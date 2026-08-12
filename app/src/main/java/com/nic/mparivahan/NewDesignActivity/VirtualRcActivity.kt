package com.nic.mparivahan.NewDesignActivity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NewDesignActivity.Adapter.MyVirtualRcAdapter
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.NrvDetails
import com.nic.mparivahan.RC.RcInterface.DeletMyRcRcDeletListner
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.DocVirtualRcBinding
import java.util.*

class VirtualRcActivity : AppCompatActivity() , DeletMyRcRcDeletListner {

    private lateinit var binding: DocVirtualRcBinding
    lateinit var  databaseHelper: DatabaseHelper
    lateinit var sessionManager: UserSessionManager

    lateinit var arrayList: ArrayList<NrvDetails>
    lateinit var myRcAdapter:MyVirtualRcAdapter
    var myRcAdapterPosition:Int = 0
    lateinit var selectedRcNumber:String
    lateinit var pDialog: ProgressDialog
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService : RcService
    private val selectedRcNo : String  = ""

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.doc_virtual_rc)
        binding = DocVirtualRcBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mRcService = RcService.getInstance(this@VirtualRcActivity)
        sessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()
    }

    @SuppressLint("SetTextI18n")
    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    private fun initUI() {
       mRcViewModel = ViewModelProvider(this, RcViewModelFactory(RcRepository(mRcService))).get(RcViewModel::class.java)

        binding.scrollView.isNestedScrollingEnabled = false
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
        binding.recyclerview.layoutManager = LinearLayoutManager(applicationContext)


        arrayList = databaseHelper.getRCDetailsList() as ArrayList<NrvDetails>

        if (arrayList.size > 0)
        {
            Log.e("test","1")
            binding.statusTxt.visibility = View.GONE
            binding.recyclerview.visibility = View.VISIBLE
            binding.recyclerview.adapter = null
            myRcAdapter = MyVirtualRcAdapter(arrayList, this, this)
            binding.recyclerview.adapter = myRcAdapter
        }
        else
        {

            binding.recyclerview.adapter = null
            binding.recyclerview.visibility = View.GONE
            binding.statusTxt.visibility = View.VISIBLE
            binding.statusTxt.text = "No Virtual RC Found"

        }

        mRcViewModel.getMyRcdeletResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("VTLD001", ignoreCase = true)) {
                    try {
                        myRcAdapter.removeItem(myRcAdapterPosition)
                        databaseHelper.deleteRCDetails(selectedRcNumber)
                        shareDiloge(this, "Virtual RC successfully deleted!")

                    } catch (error: Exception) {
                        error.printStackTrace()

                        val toast = Toast.makeText(
                            applicationContext,
                            "Unable to delete the Virtual Rc, Please try after some times",
                            Toast.LENGTH_LONG
                        )
                        toast.show()
                    }

                } else if (it.statusCode.equals("VTLD007", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to delete the Virtual Rc, Please try after some times",
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to delete the Virtual Rc, Please try after some times",
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                pDialog.dismiss()

                Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to delete the Virtual Rc, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        }

        mRcViewModel.getMyRcdeletResponseError.observe(this) {

            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext,
                "Unable to delete the Virtual Rc, Please try after some times",
                Toast.LENGTH_LONG
            )
            toast.show()

        }

        mRcViewModel.rclist.observe(this) {

            pDialog.dismiss()

            try {
                if (it.statusCode.toString().equals("NP001", true)) {
                    shareDiloge(this, "Virtual RC successfully updated!");
                } else {
                    shareDiloge(
                        this,
                        "Unable to Update the Virtual RC, Please try after some times!"
                    );
                }
            } catch (ERROR: Exception) {
                pDialog.dismiss()
                shareDiloge(this, "Unable to Update the Virtual RC, Please try after some times!");
            }
        }

        //For handling update Rc callback
        mRcViewModel.updateVirtualDocSuccess.observe(this) {

            if (it.statusCode == "VTLD001"){
                // shareDiloge(this, "Virtual Rc Successfully Updated!")
                mRcViewModel.getRcDetails(selectedRcNumber.toString(),sessionManager.getID(),this)
            }

        }

        mRcViewModel.updateVirtualDocError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            shareDiloge(this, "Unable to Update the Virtual RC, Please try after some times!")
        }


    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    override fun onDeletListnerMyRc(rc_number: String?, position: Int) {
        myRcAdapterPosition = position
        selectedRcNumber = rc_number.toString();
        if(databaseHelper.getDocIdByRc(rc_number)!=null)
        {
            pDialog.show()
            val docId = databaseHelper.getDocIdByRc(rc_number)
            mRcViewModel.deletMYRc(docId,this)

        }
    }

    //Changes regarding new update api
    override fun onUpateListner(rc: String?, position: Int) {
        /*pDialog.show()
        mRcViewModel.getRcDetails(rc.toString())
*/
        if(databaseHelper.getDocIdByRc(rc)!=null)
        {
            selectedRcNumber = rc!!
            pDialog.show()
            val docId = databaseHelper.getDocIdByRc(rc)
            mRcViewModel.update_virtualRcDoc(docId, "RC",this)

        }
    }

    fun shareDiloge(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }

}