package com.nic.mparivahan.VahanServices.VahanView

import android.Manifest
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.ContentUris
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.util.Base64
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.DMS.DInterface.DMSService
import com.nic.mparivahan.VahanServices.DMS.DMSRepository
import com.nic.mparivahan.VahanServices.DMS.DMSViewFactory
import com.nic.mparivahan.VahanServices.DMS.DmsAdapters.VDmsUploadedAdapterReupload
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsFileDetail
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUpdateRequest
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadReq
import com.nic.mparivahan.VahanServices.DMS.DmsModle.NonUploaded
import com.nic.mparivahan.VahanServices.DMS.DmsModle.Uploaded
import com.nic.mparivahan.VahanServices.DMS.DmsViewModle
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanDmsAdapterReupload
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.VahanDmsActivityReuploadBinding
import com.nic.mparivahan.dlservices.utilities.checkCameraPermission
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import com.nic.mparivahan.dlservices.utilities.comp
import java.lang.Long
import kotlin.Array
import kotlin.Boolean
import kotlin.Exception
import kotlin.Int
import kotlin.IntArray
import kotlin.String
import kotlin.arrayOf
import kotlin.let
import kotlin.toString

class VahanDmsReupload : AppCompatActivity(), VahanDmsAdapterReupload.ApplDocListItemListener,
    VDmsUploadedAdapterReupload.AppUploadeddoc {
    lateinit var pDialog: ProgressDialog
    lateinit var slotService: VahanProService
    lateinit var slotViewModel: VahanProViewModle
    lateinit var state_code: String
    lateinit var appl_no: String
    lateinit var rc_no: String
    lateinit var purpose_code: String
    lateinit var chassiNo: String
    lateinit var offCd: String
    lateinit var dmsViewModle: DmsViewModle
    lateinit var dmsService: DMSService
    lateinit var paymentRequest: BeforePaymentRequest
    lateinit var binding: VahanDmsActivityReuploadBinding
    private lateinit var imgType: String
    lateinit var adapter: VahanDmsAdapterReupload
    var non_uploaded_list: ArrayList<NonUploaded>? = null
    var position: Int = -1
    var bitmap_sel: Bitmap? = null
    lateinit var uploaded_adapter: VDmsUploadedAdapterReupload
    var uploaded_list: List<Uploaded>? = null
    private var selectedCatId: String = ""
    private var selectedSubId: String = ""
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var doc_key: String? = null
    lateinit var vahanViewModle: VahanProViewModle
    lateinit var vahanService: VahanProService


    override fun onBackPressed() {
        //  super.onBackPressed()
        val languageSession = LanguageKeySession(this)
        VUtility.exitAppPopUp(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    companion object {
        private const val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_dms_activity_reupload)
        binding = VahanDmsActivityReuploadBinding.inflate(layoutInflater)
        setContentView(binding.root)
        slotService = VahanProService.getInstance(this)
        dmsService = DMSService.getInstance(this)
        vahanService = VahanProService.getInstance(this)
        val languageSession = LanguageKeySession(this)

        createReadPermission()
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                this.getString(R.string.please_wait)
            )
        )

        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        binding.headerLayout.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )

        }

        slotViewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(slotService))
            )[VahanProViewModle::class.java]
        vahanViewModle = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(vahanService))
        )[VahanProViewModle::class.java]


        dmsViewModle = ViewModelProvider(
            this,
            DMSViewFactory(DMSRepository(dmsService))
        )[DmsViewModle::class.java]
        binding.uploadListRv.layoutManager = LinearLayoutManager(this)
        binding.uploadedList.layoutManager = LinearLayoutManager(this)

        try {
            state_code = intent.getStringExtra("state_code")!!
            appl_no = intent.getStringExtra("App_no")!!
            rc_no = intent.getStringExtra("rc_number")!!
            purpose_code = intent.getStringExtra("purpose_code")!!
            chassiNo = intent.getStringExtra("chassiNo")!!
            binding.vehicleNumber.text = "Vehicle No. : $rc_no"
            binding.applicationNo.text = "Application No. $appl_no"
            binding.serviceName.text = VContant.service_name(this, purpose_code)
            pDialog.show()
            vahanViewModle.getRcDetails(this, rc_no, state_code, purpose_code, chassiNo)

        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.submit.setOnClickListener {

            // finish()
            pDialog.show()
            vahanViewModle.checkHold(this, appl_no, state_code)
        }


        vahanViewModle.checkPostRes.observe(this) {
            pDialog.dismiss()
            finish()

        }
        vahanViewModle.checkPostResError.observe(this) {
            pDialog.dismiss()
            finish()

        }

        binding.uploadedDocList.setOnClickListener {

            if (binding.uploadedList.visibility == View.VISIBLE) {
                binding.uploadedList.visibility = View.GONE
            } else {
                binding.uploadedList.visibility = View.VISIBLE

            }
        }


        vahanViewModle.rclist1.observe(this) {
            try {
                if (!it.regn_no.isNullOrEmpty()) {
                    rcdetails = VContant.OwnerConvertRcDetails(it)
                    dmsViewModle.dmsConfig(
                        appl_no,
                        purpose_code,
                        state_code,
                        rcdetails.vehTypeAsInt!!,
                        10,
                        rcdetails
                    )
                } else {
                    pDialog.dismiss()
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }

        }

        vahanViewModle.rcListError1.observe(this) {

            pDialog.dismiss()
            //   ValidationDiloge(this, "No details found.")
        }



        dmsViewModle.dmsConfigLiveData.observe(this) {

            pDialog.dismiss()
            //Log.e("StatusCODE--> ", it.statusCode.toString())
            try {
                if (it.statusCode.equals("V001", true)) {
                    binding.linearParent.visibility = View.VISIBLE
                    binding.nextBtnFl.visibility = View.VISIBLE

                    non_uploaded_list = it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>
                    if (non_uploaded_list?.size == 0 && it.uploadDataDto?.uploadedList?.size!! > 0) {
                        //    binding.nextBtnFl.visibility = View.VISIBLE
                        binding.uploadListRv.visibility = View.GONE
                    } else if (non_uploaded_list?.size!! > 0) {
                        adapter = VahanDmsAdapterReupload(this, this, non_uploaded_list)
                        binding.uploadListRv.adapter = adapter
                    } else {
                        //   binding.nextBtnFl.visibility = View.VISIBLE
                    }

                    if (it.uploadDataDto?.uploadedList?.size!! > 0) {
                        binding.uploadedDocList.visibility = View.VISIBLE
                        uploaded_list = it.uploadDataDto?.uploadedList
                        uploaded_adapter = VDmsUploadedAdapterReupload(this, this, uploaded_list)
                        binding.uploadedList.adapter = uploaded_adapter
                    } else {
                        binding.uploadedDocList.visibility = View.GONE
                    }

                } else if (!DashUtils.is_Null(it.statusDesc.toString())) {
                    binding.linearParent.visibility = View.GONE
                    validate(
                        this,
                        it.statusDesc.toString()
                    )

                } else {
                    binding.linearParent.visibility = View.GONE
                    validate(
                        this,
                        getString(R.string.service_unavable_please_try)
                    )

                }
            } catch (e: Exception) {
                e.printStackTrace()
                binding.linearParent.visibility = View.GONE
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            }


        }


        dmsViewModle.dmsConfigLiveDataError.observe(this) {

            pDialog.dismiss()
            binding.linearParent.visibility = View.GONE
            validate(
                this,
                getString(R.string.service_unavable_please_try)
            )

        }


//upload doc response -->
        dmsViewModle.dmsUploadLiveData.observe(this) {

            try {
                if (it.statusCode.equals("V001", true)) {
                    dmsViewModle.getUploadedList(
                        appl_no,
                        purpose_code,
                        state_code,
                        rcdetails.vehTypeAsInt!!,
                        10,
                        rcdetails
                    )
                    pop_up_msg(this, "Documents has been Successfully Uploaded!")
                } else {
                    pDialog.dismiss()
                    pop_close_msg(this)

                }

            } catch (e: Exception) {
                pDialog.dismiss()
                pop_close_msg(this)
            }


        }


        dmsViewModle.dmsUploadLiveDataError.observe(this) {
            pDialog.dismiss()
            pop_close_msg(this)
        }



        dmsViewModle.dmsUploadedLiveData.observe(this) {

            pDialog.dismiss()
            // Log.e("StatusCODE--> ", it.statusCode.toString())

            if (it.statusCode.equals("V001", true)) {
                non_uploaded_list?.clear()
                non_uploaded_list = it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>?
                // Log.e("Size --> ",non_uploaded_list?.size.toString())


                if (non_uploaded_list?.size!! > 0) {
                    //  Log.e("Size --> ",non_uploaded_list?.size.toString())
                    //   non_uploaded_list?.addAll(it.uploadDataDto?.nonUploadedList as ArrayList<NonUploaded>)

                    binding.uploadListRv.adapter = null
                    adapter = VahanDmsAdapterReupload(this, this, non_uploaded_list)
                    binding.uploadListRv.adapter = adapter
                    adapter.notifyDataSetChanged()


                } else {
                    non_uploaded_list?.clear()
                    binding.uploadListRv.adapter = null
                    adapter.notifyDataSetChanged()
                }

                if (it.uploadDataDto?.uploadedList?.size!! > 0) {
                    try {
                        binding.uploadedDocList.visibility = View.VISIBLE
                        uploaded_list = it.uploadDataDto?.uploadedList
                        binding.uploadedList.adapter = null
                        uploaded_adapter = VDmsUploadedAdapterReupload(this, this, uploaded_list)
                        binding.uploadedList.adapter = uploaded_adapter
                        uploaded_adapter.notifyDataSetChanged()
                    } catch (e: Exception) {
                        e.printStackTrace()

                    }

                }

            }

        }

        dmsViewModle.dmsUploadedLiveDataError.observe(this) {

            pDialog.dismiss()
        }


// view uploaded doc
        dmsViewModle.viewUplDocLiveData.observe(this) {
            pDialog.dismiss()
            if (it.statusCode.equals("V001", true)) {
                showUplDocDiloge(this, it.fileContent)
            }
        }

        dmsViewModle.viewUplDocLiveDataError.observe(this) {

            pDialog.dismiss()
        }




        dmsViewModle.UpdateDocLiveData.observe(this) {
            pDialog.dismiss()
            if (it.statusCode.equals("V001", true)) {
                pop_of_dms_document(this, "Documents has been updated Successfully!")
            } else {
                pop_of_dms_document(this, it.statusDesc)
            }

        }

        dmsViewModle.UpdateDocLiveDataError.observe(this) {

            pDialog.dismiss()
            pop_of_dms_document(this, "Unable to update the document, Please try after sometime")

        }

    }


    private fun createReadPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] != PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Please grant permission to proceed", Toast.LENGTH_SHORT)
                    .show()
                createReadPermission()
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onUpdateDoc(pos: Int) {
        non_uploaded_list?.get(position)?.isAttached = false
        non_uploaded_list?.get(position)?.bitmap = null
        non_uploaded_list?.get(position)?.subId = ""
        non_uploaded_list?.get(position)?.catId = ""
        adapter.notifyDataSetChanged()


    }

    override fun onBrowseDoc(pos: Int, cat_id: String, sub_id: String) {

        if (checkStoragePermission(this)) {
            Log.e("calling1", pos.toString())
            imgType = "signature"
            position = pos
            selectedCatId = cat_id
            selectedSubId = sub_id
            val intent = Intent("android.intent.action.GET_CONTENT")
            intent.type = "image/*"
            getProfileLauncher.launch(intent)

        }

    }

    override fun onCapturePhoto(pos: Int, cat_id: String, sub_id: String) {
        if (checkCameraPermission(this)) {
            imgType = "photo"
            position = pos
            selectedCatId = cat_id
            selectedSubId = sub_id
            intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            getProfileLauncher.launch(intent)
        }

    }

    override fun onDelete(pos: Int) {

    }


    // upload the doc -->
    override fun onUploadDoc(pos: Int, sub_id: String, cat_id: String, bitmap: Bitmap?) {
        pDialog.show()
        position = pos
        val doc_item = DmsFileDetail(
            comp(bitmap!!),
            cat_id,
            sub_id,
            "file_" + System.currentTimeMillis() + ".jpg",
            false
        )
        val anyList: List<DmsFileDetail> = listOf<DmsFileDetail>(doc_item)
        val dmsdoc: DmsUploadReq = DmsUploadReq(appl_no.trim(), anyList, state_code.trim())
        dmsViewModle.uploadDMSdoc(dmsdoc)

    }


    var getProfileLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data: Intent? = result.data
                val bundle = data?.extras
                when (imgType) {
                    "photo" -> bundle?.let { setupPhoto(it) }
                    "signature" -> data?.let { handleImageOnKitkat(it) }
                    "photo_Update" -> bundle?.let { setupPhoto1(it) }
                    "signature_Update" -> data?.let { handleImageOnKitkat1(it) }
                }
            }
        }


    private fun handleImageOnKitkat1(data: Intent?) {
        var imagePath: String? = null
        val uri = data!!.data
        Log.v("data", "$data & $imgType& $uri")

        //DocumentsContract defines the contract between a documents provider and the platform.
        if (DocumentsContract.isDocumentUri(this, uri)) {
            val docId = DocumentsContract.getDocumentId(uri)
            if ("com.android.providers.media.documents" == uri!!.authority) {
                val id = docId.split(":")[1]
                val selsetion = MediaStore.Images.Media._ID + "=" + id
                imagePath = getImagePath(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    selsetion
                )
            } else if ("com.android.providers.downloads.documents" == uri.authority) {
                val contentUri = ContentUris.withAppendedId(
                    Uri.parse(
                        "content://downloads/public_downloads"
                    ), Long.valueOf(docId)
                )
                imagePath = getImagePath(contentUri, null)
            }
        } else if ("content".equals(uri!!.scheme, ignoreCase = true)) {
            imagePath = getImagePath(uri, null)
        } else if ("file".equals(uri.scheme, ignoreCase = true)) {
            imagePath = uri.path
        }

        renderImage1(imagePath)

    }

    @SuppressLint("Range")
    private fun getImagePath(uri: Uri?, selection: String?): String {
        var path: String? = null
        val cursor = contentResolver.query(uri!!, null, selection, null, null)
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                path = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA))
            }
            cursor.close()
        }
        return path!!
    }

    private fun setupPhoto1(bundle: Bundle) {
        val bitmap = bundle.get("data") as Bitmap?
        // mApplPhoto = base64(bitmap)
        bitmap_sel = bitmap

        if (doc_key != null) {
            pDialog.show()
            val updateRequest = DmsUpdateRequest(
                appl_no,
                doc_key!!,
                appl_no + "" + System.currentTimeMillis() + ".jpg",
                comp(bitmap!!),
                state_code
            )
            dmsViewModle.updatedoc(updateRequest)

        }
    }


    @SuppressLint("SetTextI18n")
    private fun renderImage1(imagePath: String?) {
        if (imagePath != null) {
            val bitmap = BitmapFactory.decodeFile(imagePath)
            bitmap_sel = bitmap

            if (doc_key != null) {
                pDialog.show()
                val updateRequest = DmsUpdateRequest(
                    appl_no,
                    doc_key!!,
                    appl_no + "" + System.currentTimeMillis() + ".jpg",
                    comp(bitmap!!),
                    state_code
                )
                dmsViewModle.updatedoc(updateRequest)

            }

        }
    }


    private fun setupPhoto(bundle: Bundle) {
        val bitmap = bundle.get("data") as Bitmap?
        // mApplPhoto = base64(bitmap)
        bitmap_sel = bitmap

        non_uploaded_list?.get(position)?.isAttached = true
        non_uploaded_list?.get(position)?.bitmap = bitmap_sel
        non_uploaded_list?.get(position)?.catId = selectedCatId
        non_uploaded_list?.get(position)?.subId = selectedSubId
        // adapter.notifyDataSetChanged()
        // adapter.notifyItemChanged(position)

        onUploadDoc(position, selectedSubId, selectedCatId, bitmap_sel)

    }


    private fun handleImageOnKitkat(data: Intent?) {
        var imagePath: String? = null
        val uri = data!!.data
        Log.v("data", "$data & $imgType& $uri")

        //DocumentsContract defines the contract between a documents provider and the platform.
        if (DocumentsContract.isDocumentUri(this, uri)) {
            val docId = DocumentsContract.getDocumentId(uri)
            if ("com.android.providers.media.documents" == uri!!.authority) {
                val id = docId.split(":")[1]
                val selsetion = MediaStore.Images.Media._ID + "=" + id
                imagePath = getImagePath(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    selsetion
                )
            } else if ("com.android.providers.downloads.documents" == uri.authority) {
                val contentUri = ContentUris.withAppendedId(
                    Uri.parse(
                        "content://downloads/public_downloads"
                    ), Long.valueOf(docId)
                )
                imagePath = getImagePath(contentUri, null)
            }
        } else if ("content".equals(uri!!.scheme, ignoreCase = true)) {
            imagePath = getImagePath(uri, null)
        } else if ("file".equals(uri.scheme, ignoreCase = true)) {
            imagePath = uri.path
        }

        renderImage(imagePath)
    }

    @SuppressLint("SetTextI18n")
    private fun renderImage(imagePath: String?) {
        if (imagePath != null) {
            val bitmap = BitmapFactory.decodeFile(imagePath)
            bitmap_sel = bitmap
            non_uploaded_list?.get(position)?.isAttached = true
            non_uploaded_list?.get(position)?.bitmap = bitmap_sel
            non_uploaded_list?.get(position)?.catId = selectedCatId
            non_uploaded_list?.get(position)?.subId = selectedSubId
            //  adapter.notifyItemChanged(position)

            //need to upload the service -->
            onUploadDoc(position, selectedSubId, selectedCatId, bitmap_sel)


        }
    }


    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.doc_uploading_diloge_ui)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    //
    fun pop_close_msg(context: Context?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.close_doc_upload)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    private fun convertString64ToImage(base64String: String): Bitmap? {
        val decodedString = Base64.decode(base64String, Base64.DEFAULT)
        return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
    }

    fun showUplDocDiloge(context: Context?, base64: String) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.show_dms_doc)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val image_view: ImageView = d.findViewById(R.id.images_upload)
        image_view.setImageBitmap(convertString64ToImage(base64))


        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }


    override fun onViewDoc(doc_number: String) {
        try {
            pDialog.show()
            Log.e("Print --OBJ--> ", doc_number)
            val busket = doc_number.split("/")
            dmsViewModle.viewUplDoc(busket[0].trim(), busket[2].trim(), busket[1].trim())

        } catch (e: Exception) {
            pDialog.dismiss()
            e.printStackTrace()
        }

    }

    // methord for Update the doc -- >
    override fun onUpdate(doc_number: String, code: Int) {

        doc_key = doc_number
        if (code == 1) {
            if (checkStoragePermission(this)) {
                imgType = "signature_Update"
                val intent = Intent("android.intent.action.GET_CONTENT")
                intent.type = "image/*"
                getProfileLauncher.launch(intent)
            }

        }
        if (code == 2) {
            if (checkCameraPermission(this)) {
                imgType = "photo_Update"
                intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                getProfileLauncher.launch(intent)
            }

        }
    }


    /*fun pop_up_for_validation(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()

            var intent = Intent(this, VahanDmsReupload::class.java)
            intent.putExtra("state_code", state_code)
            intent.putExtra("App_no", appl_no)
            intent.putExtra("rc_number", rc_no)
            intent.putExtra("purpose_code", purpose_code)
            intent.putExtra("off_code", offCd)
            intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
            startActivity(intent)
            finish()

        }

        d.show()
    }*/


    fun pop_of_dms_document(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.validate_pop_up_for_document)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()


        }

        d.show()
    }


    /*@SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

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


    fun checkMandatory(list: ArrayList<NonUploaded>?): Boolean {

        if (list != null) {
            if (list.size > 0) {

                Log.e("size", list.size.toString())

                list.forEach {

                    if (it.mandatory.toString().equals("Y", true)) {
                        Log.e("check", "y")
                        return true

                    }

                }

            } else {
                return false
            }

        }

        return false
    }


    // CHECK UPLOADED DOC -->

    fun checkDocForUpload(list: ArrayList<NonUploaded>?): Boolean {

        if (list != null) {
            if (list.size > 0) {

                Log.e("size", list.size.toString())

                list.forEach {

                    if (it.isAttached == true) {
                        return true
                    }
                }
            } else {
                return false
            }

        }

        return false
    }*/


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()


        }
        d.show()
    }

}