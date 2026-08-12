package com.nic.mparivahan.Dashboard.ui.Home.BottomSheetDialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatButton
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.nic.mparivahan.R

class BottomSheetDialog2 : BottomSheetDialogFragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_bottom_sheet, container, false)

        val btnScan = view.findViewById<AppCompatButton>(R.id.btnScan)
        btnScan.setOnClickListener(View.OnClickListener {
           /* var intent = Intent(activity, ScannedBarcodeActivity::class.java)
            startActivity(intent)
*/
         //   IntentIntegrator(activity).initiateScan()
        })
        return view
    }
}