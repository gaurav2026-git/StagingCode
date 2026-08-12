package com.nic.mparivahan.VahanServices.FancyServices

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.running_auction
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel.AuctionStatusModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.RunningAuctionResponseModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionFactory
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionRepository
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionRetrofitServices
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionViewModel.RunningAuctionViewModel
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanNocRtoNameAdapter
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanStateAdapter
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModle
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModleItem
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModleSubList
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityRunningAuctionBinding
import java.util.ArrayList

class RunningAuctionActivity : AppCompatActivity() {
    lateinit var binding: ActivityRunningAuctionBinding
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    //    lateinit var rc_number: String
    lateinit var back_image: ImageView
    var off_code: String? = "0"
    var isFaceless: Boolean = false
    lateinit var mRtosMaster: ArrayList<RtosMaster>
    lateinit var dlServicesViewModel: DlServicesViewModel

    private lateinit var retrofitServicefancy: RunningAuctionRetrofitServices
    private lateinit var viewModelrunningAuction: RunningAuctionViewModel

    lateinit var stateCode:String
    lateinit var rtoCode:String
    lateinit  var checkObj: RunningAuctionResponseModel
    lateinit var langSession: LanguageKeySession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // setContentView(R.layout.activity_running_auction)
        binding = ActivityRunningAuctionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService = VahanProService.getInstance(this)
        back_image = findViewById(R.id.mvvm_back)
        langSession = LanguageKeySession(this)

        binding.topHolder.vahanServiceLable.text="Show Auction Status"

        running_auction(this,binding)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )
        retrofitServicefancy = RunningAuctionRetrofitServices.getInstanceForRunningAuction(this)
        viewModelrunningAuction = ViewModelProvider(
            this,
            RunningAuctionFactory(RunningAuctionRepository(retrofitServicefancy))
        ).get(RunningAuctionViewModel::class.java)



        back_image.setOnClickListener(View.OnClickListener {

            finish()
        })

        try {
            pDialog.show()
            viewModel.getStateMaster(this)
        } catch (e: Exception) {

        }

        viewModel.StateMaster.observe(this, Observer {
            pDialog.dismiss()
          //  Log.e("got state", it.toString())
            try {
                var state = VahanStateModleSubList()
                state.clear()
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                state.add("Select State")
                val state_list: VahanStateModle = it
                state_list.add(0, state)
                val adapter = VahanStateAdapter(this, state_list)
                binding.stateSpinner.adapter = adapter
                try {
                    // pDialog.show()
                    //  viewModel.getHptDetails(rc_number)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        })


        // on click  select spinner -- >
        binding.stateSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.stateSpinner.selectedItemPosition == 0) {

                    } else {
                        pDialog.show()
                        var value = binding.stateSpinner.selectedItem as VahanStateModleSubList
                        viewModel.getRtoName2(value[0].toString())
                    }

                }

            }

        // for getting the rto list -->
        viewModel.getRtoNameLiveData.observe(this, Observer {
            pDialog.dismiss()
            try {
                // var String = rcdetails.rc_off_cd.toString()
                var rto_name = RtoNameModleItem(
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "Select RTO",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0",
                    "0"
                )
                val rto_name_list: RtoNameModle = it
                rto_name_list.add(0, rto_name)
                try {
                    //   val index = getObjectIndexFromList(rto_name_list) { a -> a.state_cd.equals(rcdetails.state_cd?.trim())}
                    stateCode= RtoNameModleItem("0",
                        "0",
                        "0",
                        "0",
                        "0",
                        "0",
                        "Select RTO",
                        "0",
                        "0",
                        "0",
                        "0",
                        "0",
                        "0"
                    ).state_cd


                } catch (e: Exception) {
                    e.printStackTrace()
                }


                val adapter = VahanNocRtoNameAdapter(this, rto_name_list)
                binding.rtoSpinner.adapter = adapter
            } catch (e: Exception) {
                e.printStackTrace()
            }

        })
        binding.rtoSpinner?.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onNothingSelected(parent: AdapterView<*>?) {

                }

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    if (binding.rtoSpinner.selectedItemPosition == 0) {

                    } else {
                        // pDialog.show()
                        var value = binding.rtoSpinner.selectedItem as RtoNameModleItem
                      //  Log.e("rtoselect",value.toString())

                        rtoCode=value.off_cd
                        //Log.e("rtoselect",rtoCode)


                    }

                }

            }


        viewModelrunningAuction.runningAuctionError.observe(this) {
            if(it.equals("SUCCESS")){
                var intent:Intent=Intent(this,RunningAuctionDetail::class.java)
                intent.putExtra("stateCode",stateCode)
                intent.putExtra("rtoCode",rtoCode)
                startActivity(intent)
            }
            else{
                showErrorMsg(it)

            }

        }

        binding.btnSubmit.setOnClickListener(View.OnClickListener {
            var array:ArrayList<Any?>
            array=binding.stateSpinner.selectedItem as ArrayList<Any?>
          //  Log.e("stateInfo2", array[0] as String)
            stateCode=array[0] as String

          //  Log.e("statertoinfo",stateCode)
           // Log.e("statertoinfor",rtoCode)

            if (validateAvail()){
                viewModelrunningAuction.runningAuction(stateCode, rtoCode)


            }
            else{

            }

        }

        )



    }


    private fun validateAvail(): Boolean {
        return when {
            binding.stateSpinner.selectedItemPosition == 0 -> {

                Toast.makeText(this, langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_SEL_STATE, this.getString(
                        R.string.please_selecr_State
                    )), Toast.LENGTH_SHORT).show()

                false
            }
            binding.rtoSpinner.selectedItemPosition == 0 -> {

                Toast.makeText(this, langSession.getPrefsData(
                    LanguageConstants.SELECT_RTO, this.getString(
                        R.string.please_select_rto
                    )), Toast.LENGTH_SHORT).show()

                false
            }

            else->
                true

        }
    }
    private fun CallFormApi() {
        if (checkObj?.message.equals("Record found.")) {
            //Log.e("auctionRespo2", checkObj?.data?.owner_name!!)
            val intent = Intent(this, RunningAuctionDetail::class.java)
            intent.putExtra("state", checkObj?.data!![0]?.state)
            intent.putExtra("rto", checkObj?.data!![0]?.rto)
            intent.putExtra("number_type", checkObj?.data!![0]?.number_type)
            intent.putExtra("reg_start", checkObj?.data!![0]?.reg_start)
            intent.putExtra("reg_close", checkObj?.data!![0]?.reg_close)
            intent.putExtra("auction_start", checkObj?.data!![0]?.auction_start)
            intent.putExtra("auction_close", checkObj?.data!![0]?.auction_close)
            intent.putExtra("auction_status", checkObj?.data!![0]?.auction_status)
            startActivity(intent)
        }
    }
        private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, this.getString(
                R.string.ok_txt
            )
        )

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}

