package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.Message

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.AadhaarVerification.ToGenerateOTPScreenForResult

class MessageContract:ActivityResultContract<Unit,String>()
{

    companion object
    {
        const val MESSAGE = "MESSAGE_CONTRACT"
    }

    override fun parseResult(resultCode: Int, intent: Intent?): String
    {
        val message = intent?.getStringExtra(MESSAGE)
        return if (message.isNullOrEmpty()) {
            "No Message Provided"
        } else {
            message
        }
    }

    override fun createIntent(context: Context, input: Unit): Intent {
        return  Intent(context, ToGenerateOTPScreenForResult::class.java)
    }

}