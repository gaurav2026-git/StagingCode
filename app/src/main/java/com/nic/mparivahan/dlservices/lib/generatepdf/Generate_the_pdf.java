package com.nic.mparivahan.dlservices.lib.generatepdf;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.CMYKColor;
import com.itextpdf.text.pdf.PdfWriter;
import com.nic.mparivahan.BuildConfig;
import com.nic.mparivahan.R;
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit;

import java.io.File;
import java.io.FileOutputStream;


public class Generate_the_pdf extends AsyncTask<ResultItemSubmit, Void, String> {

    Context context;
    ProgressDialog dialog;

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        dialog = new ProgressDialog(context);
        dialog.setMessage("Please wait..");
        dialog.setCancelable(true);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.show();

    }

    public Generate_the_pdf(Context context) {
        this.context = context;
    }


    @Override
    protected String doInBackground(ResultItemSubmit... objects) {
        String result_path;

        ResultItemSubmit parser = objects[0];

        generatePDF(context, parser.getApplicationNo(), parser);

        if (!TextUtils.isEmpty(parser.getApplicationNo())) {
            result_path = parser.getApplicationNo();
        } else {
            result_path = null;
        }


        return result_path;
    }

    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);

        if (dialog != null) {
            dialog.dismiss();
        }

        if (!TextUtils.isEmpty(s)) {
            pop_up_message(context, "Acknowledgement slip successfully saved in storage", s);


        } else {

        }
    }


    private String generatePDF(Context context, String trans_id, ResultItemSubmit parser) {
        // generateQR(result);
        //   Bitmap bitmap=stateLogo.getDrawingCache();
        String fileName = null;
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);
        try {

            String path = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.KITKAT) {
                //   path = context.getExternalFilesDir(null)+ "/mParivahan_doc";
                path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/mParivahan_doc";
                //path = Environment.getExternalStorageDirectory() + "/mParivahan_doc";
            } else {
                path = Environment.getExternalStorageDirectory() + "/mParivahan_doc";

            }
            File PDFDir = new File(path, "AcknowledgementSlip");
            if (!PDFDir.exists()) {
                if (!PDFDir.mkdirs()) {
                    Log.d("PDF_SUMMARY", "Failed to create directory!");
                }
            }
            fileName = PDFDir.getPath() + "/" + trans_id + ".pdf";
            Log.e("PDF_DIR_PATH", PDFDir.getPath());

            // Fonts
            File fontDir = new File(path, "FONTS");
            if (!fontDir.exists()) {
                if (!fontDir.mkdirs()) {
                    Log.d("mparivahan", "Failed to create font directory");
                }
            }

            String fontPath = fontDir.getPath() + "/number.ttf";
            Log.v("FONT_PATH", fontPath);
            PDFUtility.saveFileFromAssets(new File(fontPath), context);
            BaseFont baseFont = PDFUtility_DLRenewal.getBaseFont(fontPath, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);

            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();
            document.addAuthor("NIC");
            document.addCreationDate();
            Paragraph date = new Paragraph(new Paragraph(PDFUtility.getCurrentdate(),
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.NORMAL, new CMYKColor(0, 0, 0, 255))));
            date.setAlignment(Element.ALIGN_LEFT);

            document.add(date);

            document.addTitle("Acknowledgement Slip");
            document.addSubject("Acknowledgement Slip");


            Paragraph title = new Paragraph(new Paragraph("Acknowledgement Slip",
                    PDFUtility_DLRenewal.getFont(baseFont, 14, Font.BOLD, new CMYKColor(0, 0, 0, 255))));
            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);
            document.add(new Paragraph("\n"));

            document.add(PDFUtility_DLRenewal.createPDFTableInnercell(parser, "Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.NORMAL, new CMYKColor(0, 0, 0, 255)), false));


            document.add(PDFUtility_DLRenewal.createPDFTableInner_two("Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255)), true));

            document.add(PDFUtility_DLRenewal.createPDFTableInner_two_list(parser, "Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255)), true));


            document.add(PDFUtility_DLRenewal.createPDFTableInner_one_list(parser, "Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255)), true));

            Paragraph refrence = new Paragraph(new Paragraph(parser.getReferenceLink(),
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255))));
            refrence.setAlignment(Element.ALIGN_CENTER);

            document.add(refrence);
            document.add(new Paragraph("\n"));


            document.add(PDFUtility_DLRenewal.createPDFTableInner("Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255)), false));


            document.add(PDFUtility_DLRenewal.createPDFTableInner_address(parser, "Transaction No :",
                    "result",
                    "Receipt",
                    "result.getReceiptNumber()",
                    PDFUtility_DLRenewal.getFont(baseFont, 8, Font.BOLD, new CMYKColor(0, 0, 0, 255)), false));


            document.close();
            writer.close();


            Log.e("Tag-123", fileName);
            return fileName;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void openGeneratedPDF(Context context, String filePath) {
        //  String path = context.getExternalFilesDir(null) + "/mParivahan_DOC/AcknowledgementSlip/" + filePath + ".pdf";
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/mParivahan_DOC/AcknowledgementSlip/" + filePath + ".pdf";
        //String path = Environment.getExternalStorageDirectory() + "/mParivahan_DOC/AcknowledgementSlip/" + filePath + ".pdf";
        File pdfFile = new File(path);
        Uri path1 = FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + ".provider", pdfFile);
        Log.e("create pdf uri path==>", "" + path1);

        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(path1, "application/pdf");
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            context.startActivity(intent);
            //finish();
        } catch (Exception e) {
            Toast.makeText(context, "No Application available to view pdf", Toast.LENGTH_LONG).show();
        }

    }

    public void pop_up_message(final Context context, String message, final String file_name) {
        final Dialog d = new Dialog(context);
        d.setContentView(R.layout.validation_diloge);
        d.setCancelable(false);
        d.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        d.getWindow().getAttributes().windowAnimations = R.style.PauseDialogAnimation;

        TextView meessage = (TextView) d.findViewById(R.id.text2);
        TextView ok_button = d.findViewById(R.id.ok);
        meessage.setText(message);

        ok_button.setOnClickListener(v -> {
            d.dismiss();
            openGeneratedPDF(context, file_name);
        });
        d.show();

    }
}

