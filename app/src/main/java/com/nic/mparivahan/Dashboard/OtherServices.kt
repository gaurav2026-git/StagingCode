package com.nic.mparivahan.Dashboard

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Checkpost.CheckPostReceiptStatus
import com.nic.mparivahan.Checkpost.DownloadCheckPostReceipt2
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterActivity
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusActivity
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyNumberStatus
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeeReceipt
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateDownload
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanApplication
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanWithdraw
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanView.VahanMainViewScreen
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.VersionService
import com.nic.mparivahan.Welcome.ViewModel.MyViewModelFactory
import com.nic.mparivahan.Welcome.ViewModel.WelcomeViewModel
import com.nic.mparivahan.databinding.MvvmNewPinBinding
import com.nic.mparivahan.databinding.OtherserviceLayoutBinding


class OtherServices : AppCompatActivity()
{
    private lateinit var binding: OtherserviceLayoutBinding
    @SuppressLint("SetTextI18n")

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = OtherserviceLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.nexgenarrow.setOnClickListener(View.OnClickListener {

            finish()
        })

        binding.fancyNoAvaliableStatus.setOnClickListener(View.OnClickListener {

            var otherServiceViewMore = Intent(this, AvailableFancyNumberStatus::class.java)
            otherServiceViewMore.putExtra("ServiceName","Available Fancy No. Status")
            startActivity(otherServiceViewMore)
        })

        binding.fancyNoAllocateStatus.setOnClickListener(View.OnClickListener {

            var otherServiceViewMore = Intent(this, AuctionStatusActivity::class.java)
            otherServiceViewMore.putExtra("ServiceName","Auction Status")
            startActivity(otherServiceViewMore)
        })

        binding.downloadFancyReceipt.setOnClickListener(View.OnClickListener {

            var otherServiceViewMore = Intent(this, FancyFeeReceipt::class.java)
            otherServiceViewMore.putExtra("ServiceName","View Fancy No. Fee Receipt")
            startActivity(otherServiceViewMore)
        })

        binding.viewAllotmentLetter.setOnClickListener(View.OnClickListener {

            var otherServiceViewMore = Intent(this, AllotmentLetterActivity::class.java)
            otherServiceViewMore.putExtra("ServiceName","View Allotment Letter")
            startActivity(otherServiceViewMore)

        })

        binding.puccDownload.setOnClickListener(View.OnClickListener {
            var otherServiceViewMore = Intent(this, PUCCCertificateDownload::class.java)
            otherServiceViewMore.putExtra("ServiceName","Download PUC Certificate")
            startActivity(otherServiceViewMore)


        })
        binding.checkpostfeereceipt.setOnClickListener(View.OnClickListener {

            var otherServiceViewMore = Intent(this, CheckPostReceiptStatus::class.java)
            otherServiceViewMore.putExtra("ServiceName","CheckPost Receipt Status")
            startActivity(otherServiceViewMore)

        })
        binding.viewtaxreceipt.setOnClickListener(View.OnClickListener {
            var otherServiceViewMore = Intent(this,DownloadCheckPostReceipt2::class.java)
            otherServiceViewMore.putExtra("ServiceName","View CheckPost Tax Receipt")
            startActivity(otherServiceViewMore)
       })
    }
}