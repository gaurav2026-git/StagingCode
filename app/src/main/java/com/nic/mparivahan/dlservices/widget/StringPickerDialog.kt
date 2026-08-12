package com.nic.mparivahan.dlservices.widget

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import java.util.*

class StringPickerDialog : DialogFragment() {
    private val items: MutableList<String> = ArrayList()
    private var title: String? = null
    private var listener: OnSelectedListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val args = arguments
        val newItems: List<String>? = args!!.getStringArrayList(ARGS_ITEMS)
        if (newItems != null) {
            items.clear()
            items.addAll(newItems)
        }
        title = args.getString(ARGS_TITLE)
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireActivity())
        if (!TextUtils.isEmpty(title)) {
            builder.setTitle(title)
        }
        builder.setItems(items.toTypedArray()) { dialog: DialogInterface?, which: Int ->
            if (listener != null) {
                listener!!.onSelect(items[which], which)
            }
        }
        return builder.create()
    }

    interface OnSelectedListener {
        fun onSelect(`val`: String?, which: Int)
    }

    fun setOnSelectedListener(listener: OnSelectedListener?) {
        this.listener = listener
    }

    companion object {
        private const val ARGS_ITEMS = "items"
        private const val ARGS_TITLE = "title"
        fun newInstance(title: String?, items: List<String>): StringPickerDialog {
            val args = Bundle()
            args.putStringArrayList(ARGS_ITEMS, items as ArrayList<String>)
            args.putString(ARGS_TITLE, title)
            val fragment = StringPickerDialog()
            fragment.arguments = args
            return fragment
        }
    }
}