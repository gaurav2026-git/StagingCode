package com.nic.mparivahan.NewDesignActivity

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.myDoc
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.FetchVahanLog.FetchVahanViews.FetchVahanTransactions
import com.nic.mparivahan.R
import com.nic.mparivahan.RcSearchHistory
import com.nic.mparivahan.databinding.NewMyDocActivityBinding

class MyDocActivity : AppCompatActivity() {

    private lateinit var binding: NewMyDocActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.new_my_doc_activity)
        binding = NewMyDocActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        myDoc(this@MyDocActivity, binding)
        try
        {
            setClickListner()
        }
        catch (e: Exception)
        {
            e.printStackTrace()
        }


        binding.rcHistoryclick.setOnClickListener{

            var intent = Intent(this, RcSearchHistory::class.java)
            intent.putExtra("RC",1)
            startActivity(intent)

        }

        binding.rcHistoryTxt.setOnClickListener {

            var intent = Intent(this, RcSearchHistory::class.java)
            intent.putExtra("RC",1)
            startActivity(intent)

        }

        binding.dlSearchHistory.setOnClickListener{

            var intent = Intent(this, RcSearchHistory::class.java)
            intent.putExtra("RC",2)
            startActivity(intent)


        }


        binding.licHistorTxt.setOnClickListener{

            var intent = Intent(this, RcSearchHistory::class.java)
            intent.putExtra("RC",2)
            startActivity(intent)

        }
    }

    private fun setClickListner() {
        binding.virtualRcTv.setOnClickListener {

            Handler(Looper.myLooper()!!).postDelayed({
                val virtualRc = Intent(
                    this,
                    VirtualRcActivity::class.java
                )
                startActivity(virtualRc)
            }, 500)
        }

        binding.virtualRcTvViewall.setOnClickListener(View.OnClickListener {
            val virtualRc = Intent(
                this,
                VirtualRcActivity::class.java
            )
            startActivity(virtualRc)


        })

        binding.virtualDLTv.setOnClickListener {

            Handler(Looper.myLooper()!!).postDelayed(Runnable {
                val virtualDL = Intent(
                    this,
                    VirtualDlActivity::class.java
                )
                startActivity(virtualDL)
            }, 500)
        }

        binding.virtualDLTvViewall.setOnClickListener(View.OnClickListener {
            val virtualDL = Intent(
                this,
                VirtualDlActivity::class.java
            )
            startActivity(virtualDL)
        })


        binding.cardVahan.setOnClickListener(View.OnClickListener {
            val vtClick = Intent(
                this,
                FetchVahanTransactions::class.java
            )
            vtClick.putExtra("trans_val", "1")
            startActivity(vtClick)
        })

        binding.cardDl.setOnClickListener(View.OnClickListener {
            val dtClick = Intent(
                this,
                FetchVahanTransactions::class.java
            )
            dtClick.putExtra("trans_val", "2")
            startActivity(dtClick)
        })

        binding.cardChallan.setOnClickListener(View.OnClickListener {
            val ctClick = Intent(
                this,
                FetchVahanTransactions::class.java
            )
            ctClick.putExtra("trans_val", "3")
            startActivity(ctClick)
        })


        binding.challanReceiptTv.setOnClickListener {
//            binding.challanReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_selected)
//            binding.virtualRcTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualDLTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptDlTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.taxReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//
//            binding.challanReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.white))
//            binding.virtualRcTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualDLTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptDlTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.taxReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
            availableSoonMsg("No Record available")

        }

        binding.challanReceiptTvViewall.setOnClickListener(View.OnClickListener {
            availableSoonMsg("No Record available")


        })


        binding.feeReceiptTv.setOnClickListener {
//            binding.challanReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualRcTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualDLTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_selected)
//            binding.feeReceiptDlTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.taxReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//
//            binding.challanReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualRcTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualDLTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.white))
//            binding.feeReceiptDlTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.taxReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
            availableSoonMsg("No Record available")
        }

        binding.feeReceiptTvViewall.setOnClickListener(View.OnClickListener {
            availableSoonMsg("No Record available")


        })


        binding.feeReceiptDlTv.setOnClickListener {
//            binding.challanReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualRcTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualDLTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptDlTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_selected)
//            binding.taxReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//
//            binding.challanReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualRcTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualDLTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptDlTv.setTextColor(ContextCompat.getColor(this, R.color.white))
//            binding.taxReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
            availableSoonMsg("No Record available")
        }

        binding.feeReceiptDlTvViewall.setOnClickListener(View.OnClickListener {
            availableSoonMsg("No Record available")


        })


        binding.taxReceiptTv.setOnClickListener {
//            binding.challanReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualRcTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.virtualDLTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.feeReceiptDlTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_unselected)
//            binding.taxReceiptTv.background =
//                ContextCompat.getDrawable(this, R.drawable.my_doc_bg_selected)
//
//            binding.challanReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualRcTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.virtualDLTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.feeReceiptDlTv.setTextColor(ContextCompat.getColor(this, R.color.dove_grey))
//            binding.taxReceiptTv.setTextColor(ContextCompat.getColor(this, R.color.white))
            availableSoonMsg("No Record available")
        }

        binding.taxReceiptTvViewall.setOnClickListener(View.OnClickListener {
            availableSoonMsg("No Record available")


        })


        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun availableSoonMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener { d.dismiss() }
        d.show()
    }


}