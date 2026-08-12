package com.nic.mparivahan.dlservices.lib.generatepdf;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.ByteMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.nic.mparivahan.R;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

/**
 * Created by Deepak Nishad on 28-Jul-16.
 */
public class PDFUtility {
    private static int mYear;
    private static int mMonth;
    private static int mDay;

    public static String parseDate(String timestamp, String sourceFormat, String targetFormat)
    {
        try {
            return new SimpleDateFormat(targetFormat).format(new SimpleDateFormat(sourceFormat).parse(timestamp));
        } catch (ParseException e) {
            e.printStackTrace();
            return timestamp;
        }
    }



    //By Abhinav
    public static boolean isNetworkConnectivity(Context activity) {
        ConnectivityManager cm = (ConnectivityManager) activity
                .getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = cm.getActiveNetworkInfo();
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public static Bitmap generateQrCode(String myCodeText) throws WriterException {
        Hashtable<EncodeHintType, ErrorCorrectionLevel> hintMap = new Hashtable<EncodeHintType, ErrorCorrectionLevel>();
        hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H); // H = 30% damage
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        int size = 384;
        ByteMatrix bitMatrix = qrCodeWriter.encode(myCodeText, BarcodeFormat.QR_CODE, size, size, hintMap);
        //int width = bitMatrix.width();
        Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565);
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                bmp.setPixel(y, x, bitMatrix.get(x, y) == 0 ? Color.BLACK : Color.WHITE);
            }
        }
        return bmp;
    }

    public static String getDeviceName()
    {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer))
        {
            return capitalize(model);
        }
        else
        {
            return capitalize(manufacturer) + " " + model;
        }
    }

    private static String capitalize(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        char first = s.charAt(0);
        if (Character.isUpperCase(first)) {
            return s;
        } else {
            return Character.toUpperCase(first) + s.substring(1);
        }
    }



    public static void showAlertBox1(final Context context, String message, String positive, String negative) {

        //     Log.e("message", message);
        Activity activity = null;
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> alltasks = am.getRunningTasks(1);
        activity = (Activity) context;
        String activityName = activity.getPackageName() + "." + activity.getLocalClassName();
        // Log.e("CONTEXT_CLASS: ", String.valueOf(activity.getPackageName()+"."+activity.getLocalClassName()));
        for (ActivityManager.RunningTaskInfo aTask : alltasks) {

            //Log.v("CLASS", "CLASS: " + (aTask.topActivity.getClassName()));

            if (activityName.equalsIgnoreCase((aTask.topActivity.getClassName()))) {

                //  Log.v("CLASS", "IN the alert: " + (aTask.topActivity.getClassName()));
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setMessage(message);
                alertDialog.setCancelable(false);
                alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which)
                    {

                      /*  Intent intent = new Intent(context, D.class);
                        intent.putExtra("CALLFROM", "MDL");
                        intent.putExtra("dob",1);
                        context.startActivity(intent);
                        ((Activity)context).overridePendingTransition(R.anim.activity_in, R.anim.activity_out);
                        ((Activity)context).finish();
                        dialog.cancel();*/


                        dialog.cancel();
                    }
                });
                if (negative != null && negative.length() > 0) {
                    alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                }
                alertDialog.show();
            }
        }

        // if (context instanceof HomeActivity) {


         /*   AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
            alertDialog.setMessage(message);
            alertDialog.setCancelable(false);
            alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            if (negative != null && negative.length() > 0) {
                alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
            }
            alertDialog.show();*/
        // }

    }






    public static String saveFiletoInternalStorage(Bitmap bitmap, Context context, String dlNo) {

        ContextWrapper cw = new ContextWrapper(context);
        File directory = cw.getDir("rc", Context.MODE_PRIVATE);
        File file = new File(directory, dlNo + ".png");
        if (!file.exists())
        {
            Log.d("path DAKSH", file.toString());
            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                fos.close();
                return file.getPath();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }

        }
        else
        {
            file.delete();
            Log.d("path DAKSH", file.toString());
            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                fos.close();
                return file.getPath();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        //  return null;
    }






    public static void showAlertBox(final Context context, String message, String positive, String negative) {

        Log.e("message", message);
        Activity activity = null;
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> alltasks = am.getRunningTasks(1);
        activity = (Activity) context;
        String activityName = activity.getPackageName() + "." + activity.getLocalClassName();
        // Log.e("CONTEXT_CLASS: ", String.valueOf(activity.getPackageName()+"."+activity.getLocalClassName()));
        for (ActivityManager.RunningTaskInfo aTask : alltasks) {

            //Log.v("CLASS", "CLASS: " + (aTask.topActivity.getClassName()));

            if (activityName.equalsIgnoreCase((aTask.topActivity.getClassName()))) {

                //  Log.v("CLASS", "IN the alert: " + (aTask.topActivity.getClassName()));
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setMessage(message);
                alertDialog.setCancelable(false);
                alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

//                        Intent intent = new Intent(context, DLActivity.class);
//                        intent.putExtra("CALLFROM", "MDL");
//                        context.startActivity(intent);
//                        ((Activity)context).overridePendingTransition(R.anim.activity_in, R.anim.activity_out);
//                        ((Activity)context).finish();
//                        dialog.cancel();


                        dialog.cancel();
                    }
                });
                if (negative != null && negative.length() > 0) {
                    alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                }
                alertDialog.show();
            }
        }

        // if (context instanceof HomeActivity) {


         /*   AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
            alertDialog.setMessage(message);
            alertDialog.setCancelable(false);
            alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            if (negative != null && negative.length() > 0) {
                alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
            }
            alertDialog.show();*/
        //}

    }

//    public static void showMyAlertBox(final Context context, String message, String positive, String negative)
//    {
//                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
//                alertDialog.setMessage(message);
//                alertDialog.setCancelable(false);
//                alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog, int which)
//                    {
//                        dialog.cancel();
//
//                    }
//                });
//                alertDialog.show();
//    }



    //Get the Rc by --


    public static void showAlertBox_share(final Context context, String message, String positive, String negative) {

        //  Log.e("message", message);
        Activity activity = null;
        ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningTaskInfo> alltasks = am.getRunningTasks(1);
        activity = (Activity) context;
        String activityName = activity.getPackageName() + "." + activity.getLocalClassName();
        // Log.e("CONTEXT_CLASS: ", String.valueOf(activity.getPackageName()+"."+activity.getLocalClassName()));
        for (ActivityManager.RunningTaskInfo aTask : alltasks) {

            //Log.v("CLASS", "CLASS: " + (aTask.topActivity.getClassName()));

            if (activityName.equalsIgnoreCase((aTask.topActivity.getClassName()))) {

                //  Log.v("CLASS", "IN the alert: " + (aTask.topActivity.getClassName()));
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setMessage(message);
                alertDialog.setCancelable(false);
                alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {

                      /*  Intent intent = new Intent(context, RCActivity.class);
                        intent.putExtra("CALLFROM", "NRC");
                        context.startActivity(intent);
                        ((Activity)context).overridePendingTransition(R.anim.activity_in, R.anim.activity_out);
                        ((Activity)context).finish();
                        dialog.cancel();*/


                        dialog.cancel();
                    }
                });
                if (negative != null && negative.length() > 0) {
                    alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                }
                alertDialog.show();
            }
        }

        //if (context instanceof HomeActivity) {


         /*   AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
            alertDialog.setMessage(message);
            alertDialog.setCancelable(false);
            alertDialog.setPositiveButton(positive, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            if (negative != null && negative.length() > 0) {
                alertDialog.setNegativeButton(negative, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
            }
            alertDialog.show();*/
        // }

    }



    public static String getXMLRequestForEKYC(String aadhaarNo, boolean isAuth, boolean isEKYC, boolean isOTP, String otp) {
        DocumentBuilder builder = null;
        try {
            builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document document = builder.newDocument();
            Element root = document.createElement("doAadhaarRequest");
            document.appendChild(root);

            Element aadhaarNoElement = document.createElement("aadhaar_no");
            aadhaarNoElement.setTextContent(aadhaarNo);
            root.appendChild(aadhaarNoElement);

            Element biometricsElement = document.createElement("biometrics");
            //biometricsElement.setTextContent("");
            root.appendChild(biometricsElement);

            Element isAuthElement = document.createElement("isAuth");
            isAuthElement.setTextContent(String.valueOf(isAuth));
            root.appendChild(isAuthElement);

            Element isEkycElement = document.createElement("isEkyc");
            isEkycElement.setTextContent(String.valueOf(isEKYC));
            root.appendChild(isEkycElement);

            Element isOTPElement = document.createElement("isOTP");
            isOTPElement.setTextContent(String.valueOf(isOTP));
            root.appendChild(isOTPElement);

            Element otpElement = document.createElement("otp");
            otpElement.setTextContent(otp);
            root.appendChild(otpElement);
            return PDFUtility.getStringFromDocument(document);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String getStringFromDocument(Document doc) {
        try {
            DOMSource domSource = new DOMSource(doc);
            StringWriter writer = new StringWriter();
            StreamResult result = new StreamResult(writer);
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.transform(domSource, result);
            return writer.toString();
        } catch (TransformerException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static void showToast(Context context, String message, int duration) {
        Toast.makeText(context, message, duration).show();
    }

    public static String saveFileToStorage(Bitmap bitmap, File imageFile) {
        try {
            //   Log.v("FILE_PATH", imageFile.getPath());
            FileOutputStream outStream = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outStream);
            outStream.flush();
            outStream.close();
            return imageFile.getPath();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getStateCode(String regNo) {
        try {
            return regNo.substring(0, Math.min(regNo.length(), 2));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getEncodedString(String path, Bitmap.CompressFormat compressFormat, int quality, int width, int height) {
        //  Log.v("Path", path);
        if (path != null && path.length() > 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = 3;
            Bitmap bitmap = BitmapFactory.decodeFile(path,
                    options);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            Bitmap result = Bitmap.createScaledBitmap(bitmap, width, height, false);
            result.compress(compressFormat, quality, stream);
            byte[] byteArray = stream.toByteArray();
            return Base64.encodeToString(byteArray, Base64.DEFAULT);
        }
        return "";
    }

    public static Bitmap decodeBase64Bitmap(String encodedImage) {
        try {
            byte[] decodedString = Base64.decode(encodedImage, Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String encodeToBase64(Bitmap image, Bitmap.CompressFormat compressFormat, int quality, int width, int height) {
        image = Bitmap.createScaledBitmap(image, width, height, false);
        ByteArrayOutputStream byteArrayOS = new ByteArrayOutputStream();
        image.compress(compressFormat, quality, byteArrayOS);
        return Base64.encodeToString(byteArrayOS.toByteArray(), Base64.DEFAULT);
    }

    public static Bitmap decodeBase64(String input) {
        byte[] decodedBytes = Base64.decode(input, 0);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }


    public static String getCurrentdate() {
        try {

            DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
            Date date = new Date();
            return dateFormat.format(date);
        } catch (Exception e)
        {
            e.printStackTrace();
            return "--";
        }
    }


    public static boolean appInstalledOrNot(Context context, String uri) {
        PackageManager pm = context.getPackageManager();
        try {
            pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }

    public static boolean isDateValid(String dateToValidate, String dateFromat) {
        if (dateToValidate == null) {
            return false;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(dateFromat);
        sdf.setLenient(false);
        try { //if not valid, it will throw ParseException
            Date date = sdf.parse(dateToValidate);
            System.out.println(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public static void openDatePickerDialog(final Context context, final EditText editText) {
        final Calendar cal = Calendar.getInstance();
        mYear = cal.get(Calendar.YEAR);
        mMonth = cal.get(Calendar.MONTH);
        mDay = cal.get(Calendar.DAY_OF_MONTH);

        final DatePickerDialog.OnDateSetListener datePickerListener = new DatePickerDialog.OnDateSetListener() {
            public void onDateSet(DatePicker view, int selectedYear,
                                  int selectedMonth, int selectedDay) {
                String date = selectedDay + "-" + (selectedMonth + 1) + "-" + selectedYear;
                mYear = selectedYear;
                mMonth = selectedMonth;
                mDay = selectedDay;
                editText.setText(date);
            }
        };
        final DatePickerDialog datePickerDialog = new DatePickerDialog(
                context, datePickerListener,
                mYear, mMonth, mDay);

        datePickerDialog.setButton(DialogInterface.BUTTON_NEGATIVE,
                context.getString(R.string.cancel),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        if (which == DialogInterface.BUTTON_NEGATIVE) {
                            dialog.cancel();
//editText.setText("");
                        }
                    }
                });
        datePickerDialog.setButton(DialogInterface.BUTTON_POSITIVE,
                context.getString(R.string.Ok), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        if (which == DialogInterface.BUTTON_POSITIVE) {
                            DatePicker datePicker = datePickerDialog
                                    .getDatePicker();
                            datePickerListener.onDateSet(datePicker,
                                    datePicker.getYear(),
                                    datePicker.getMonth(),
                                    datePicker.getDayOfMonth());
                        }
                    }
                });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    public static void printLargeLog(String response) {
        if (response.length() > 3000) {
            //  Log.i(TAG, response.substring(0, 3000));
            printLargeLog(response.substring(3000));
        } else {
            //   Log.i(TAG, response);
        }
    }

    /*
      Changes by kishan singh
     */


    public static ProgressDialog showProgressDialog(Context context, String message) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setMessage(message);
        progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setIndeterminate(true);
        progressDialog.show();
        return progressDialog;
    }


    @SuppressLint("ObsoleteSdkInt")
    public static void dismissProgressDialog(ProgressDialog dialog) {
        if (dialog != null && dialog.isShowing()) {

            Context context = ((ContextWrapper) dialog.getContext()).getBaseContext();

            if (context instanceof Activity) {

                if (!((Activity) context).isFinishing()) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                        if (!((Activity) context).isDestroyed()) {
                            dismissWithExceptionHandling(dialog);
                        }
                    } else {
                        dismissWithExceptionHandling(dialog);
                    }
                }
            } else
                dismissWithExceptionHandling(dialog);
        }
    }


    private static void dismissWithExceptionHandling(ProgressDialog dialog) {
        try {
            dialog.dismiss();
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isNotNullEmpty(Object object) {


        if (object == null)
            return false;
        else if (object == "null")
            return false;
        else if (object instanceof Collection<?>)
            return !((Collection<?>) object).isEmpty();
        else if (object instanceof String) {

            String s = (String) object;

            if (isEmpty((String) object)) {
                return false;
            }

            if (s.equalsIgnoreCase("null")) {
                return false;
            }


        }
        return true;
    }

    public static boolean isEmpty(String s) {

        if (s == null)
            return true;
        else return s.equals("");

    }


    public static void saveFileFromAssets(File file, Context context) {
        AssetManager assetManager = context.getAssets();
        InputStream in = null;
        OutputStream out = null;
        Log.e("SAVE_FILE_FROM_ASSETS", file.getName());
        try {
            in = assetManager.open("fonts/" + file.getName());
            out = new BufferedOutputStream(new FileOutputStream(file));
            copyFile(in, out);
            in.close();
            in = null;
            out.flush();
            out.close();
            out = null;
        } catch (Exception e) {
            Log.e("SAVE_FILE_FROM_ASSETS", e.getMessage());
        }
    }


    private static void copyFile(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[1024];
        int read;
        while ((read = in.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
    }



    public static String getDeviceModel() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            return capitalize(model);
        }
        return capitalize(manufacturer) + " " + model;
    }



}
