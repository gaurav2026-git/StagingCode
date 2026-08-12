package com.nic.mparivahan.RC.Alert_Box_WBtn;

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Window
import android.widget.LinearLayout
import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanMultiService.AlertBox.AlertDialogAdapter

class Alert_Box_Without_Button {
    companion object {
        fun myCustomAlert(context: Context, listtitletxt: ArrayList<String>?,listdesctxt: ArrayList<String>?) {
            var dialog = Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.activity_alert_box_without_button)
            dialog.getWindow()?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            var dialogButton = dialog.findViewById<AppCompatImageView>(R.id.btnClose)
            var recycle_servie=dialog.findViewById<RecyclerView>(R.id.impound_list_alert)
            var adapter= Alert_Box_Adapter_Custom(context,listtitletxt,listdesctxt)
            recycle_servie.hasFixedSize()
            recycle_servie.layoutManager= LinearLayoutManager(context)
            recycle_servie.adapter=adapter
            dialogButton.setOnClickListener {
                dialog.dismiss()
            }

            dialog.show()

        }
    }
}


