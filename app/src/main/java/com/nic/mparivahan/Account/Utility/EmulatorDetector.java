package com.nic.mparivahan.Account.Utility;

import static androidx.core.content.ContextCompat.getSystemService;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.util.Log;

import com.nic.mparivahan.Conts.Contstant;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

public class EmulatorDetector {

    private static final String TAG = "EmulatorDetector";

    private static int rating = -1;
    public static String NOX_FILES [] = { "fstab.nox", "init.nox.rc", "ueventd.nox.rc"};

    public static String GENY_FILES [] = { "/dev/socket/genyd",
            "/dev/socket/baseband_genyd"};

    public static String PIPES [] = { "/dev/socket/qemud",
            "/dev/qemu_pipe"
    };

    public static String X86_FILES [] = { "ueventd.android_x86.rc",
            "x86.prop",
            "ueventd.ttVM_x86.rc",
            "init.ttVM_x86.rc",
            "fstab.ttVM_x86",
            "fstab.vbox86",
            "init.vbox86.rc",
            "ueventd.vbox86.rc"};


    private static String  ANDY_FILES []= {
            "fstab.andy",
            "ueventd.andy.rc"
    };

    /**
     * Detects if app is currenly running on emulator, or real device.
     * @return true for emulator, false for real devices
     */


    public static boolean isEmulator() {
        int newRating = 0;
      //  logcat();
        if(rating < 0)
        {
            if (Build.PRODUCT.contains("sdk") ||
                    Build.PRODUCT.contains("Andy") ||
                    Build.PRODUCT.contains("ttVM_Hdragon") ||
                    Build.PRODUCT.contains("google_sdk") ||
                    Build.PRODUCT.contains("Droid4X") ||
                    Build.PRODUCT.contains("nox") ||
                    Build.PRODUCT.contains("sdk_x86") ||
                    Build.PRODUCT.contains("sdk_google") ||
                    Build.PRODUCT.contains("vbox86p")) {
                newRating++;
            }

            if (Build.MANUFACTURER.equals("unknown") ||
                    Build.MANUFACTURER.equals("Genymotion") ||
                    Build.MANUFACTURER.contains("Andy") ||
                    Build.MANUFACTURER.contains("MIT") ||
                    Build.MANUFACTURER.contains("nox") ||
                    Build.MANUFACTURER.contains("TiantianVM")){
                newRating++;
            }
            if(Build.getRadioVersion().isEmpty())
            {
                newRating++;
                return true;
            }

            if (Build.BRAND.equals("generic") ||
                    Build.BRAND.equals("generic_x86") ||
                    Build.BRAND.equals("TTVM") ||
                    Build.BRAND.contains("Andy")) {
                newRating++;
            }

            if (Build.DEVICE.contains("generic") ||
                    Build.DEVICE.contains("generic_x86") ||
                    Build.DEVICE.contains("Andy") ||
                    Build.DEVICE.contains("ttVM_Hdragon") ||
                    Build.DEVICE.contains("Droid4X") ||
                    Build.DEVICE.contains("nox") ||
                    Build.DEVICE.contains("generic_x86_64") ||
                    Build.DEVICE.contains("vbox86p")) {
                newRating++;
            }

            if (Build.MODEL.equals("sdk") ||
                    Build.MODEL.equals("google_sdk") ||
                    Build.MODEL.contains("Droid4X") ||
                    Build.MODEL.contains("TiantianVM") ||
                    Build.MODEL.contains("Andy") ||
                    Build.MODEL.equals("Android SDK built for x86_64") ||
                    Build.MODEL.equals("Android SDK built for x86")) {
                newRating++;
            }

            if (Build.HARDWARE.equals("goldfish") ||
                    Build.HARDWARE.equals("vbox86") ||
                    Build.HARDWARE.contains("nox") ||
                    Build.HARDWARE.contains("ttVM_x86")) {
                newRating++;
            }

            if (Build.FINGERPRINT.contains("generic/sdk/generic") ||
                    Build.FINGERPRINT.contains("generic_x86/sdk_x86/generic_x86") ||
                    Build.FINGERPRINT.contains("Andy") ||
                    Build.FINGERPRINT.contains("ttVM_Hdragon") ||
                    Build.FINGERPRINT.contains("generic_x86_64") ||
                    Build.FINGERPRINT.contains("generic/google_sdk/generic") ||
                    Build.FINGERPRINT.contains("vbox86p") ||
                    Build.FINGERPRINT.contains("generic/vbox86p/vbox86p")) {
                newRating++;
            }

            try {
                String opengl = android.opengl.GLES20.glGetString(android.opengl.GLES20.GL_RENDERER);
                if (opengl != null){
                    if( opengl.contains("Bluestacks") ||
                            opengl.contains("Translator")
                    )
                        newRating += 10;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try
            {
                Log.e("calling", "files");
                File sharedFolder = new File(Environment
                        .getExternalStorageDirectory().toString()
                        + File.separatorChar
                        + "windows"
                        + File.separatorChar
                        + "BstSharedFolder");

                if (sharedFolder.exists() || checkFiles(NOX_FILES) ||(checkFiles(GENY_FILES)
                        || checkFiles(ANDY_FILES) || checkFiles(X86_FILES) || checkFiles(PIPES)))
                {
                    newRating += 10;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if(Contstant.Nexgendebug)
            {
                rating = 1;

            }
            else
            {
                rating = newRating;
            }
        }

        return rating > 3;
    }






    public static Boolean checkFiles(String[] targets)  {
        // Log.e("calling", "nox");
        for (int i =0;i<targets.length;i++) {
            //   Log.e("calling", ""+i);
            File file =  new File(targets[i]);
            if (file.exists())
            {
                // Log.e("calling", "true");

                return true;
            }
        }
        return false;
    }

    /**
     * Returns string with human-readable listing of Build.* parameters used in {@link #isEmulator()} method.
     * @return all involved Build.* parameters and its values
     */
    public static String getDeviceListing() {
        return "Build.PRODUCT: " + Build.PRODUCT + "\n" +
                "Build.MANUFACTURER: " + Build.MANUFACTURER + "\n" +
                "Build.BRAND: " + Build.BRAND + "\n" +
                "Build.DEVICE: " + Build.DEVICE + "\n" +
                "Build.MODEL: " + Build.MODEL + "\n" +
                "Build.HARDWARE: " + Build.HARDWARE + "\n" +
                "Build.FINGERPRINT: " + Build.FINGERPRINT + "\n" +
                "Build.TAGS: " + Build.TAGS + "\n" +
                "Build.TAGS: " + Build.CPU_ABI + "\n" +
                "Build.Radio: " + Build.getRadioVersion()+"\n"+
                "GL_RENDERER: " +android.opengl.GLES20.glGetString(android.opengl.GLES20.GL_RENDERER) + "\n" +
                "GL_VENDOR: " +android.opengl.GLES20.glGetString(android.opengl.GLES20.GL_VENDOR) + "\n" +
                "GL_VERSION: " +android.opengl.GLES20.glGetString(android.opengl.GLES20.GL_VERSION) + "\n" +
                "GL_EXTENSIONS: " +android.opengl.GLES20.glGetString(android.opengl.GLES20.GL_EXTENSIONS) + "\n";
    }

    /**
     * Prints all Build.* parameters used in {@link #isEmulator()} method to logcat.
     */
    public static void logcat() {
        Log.e(TAG, getDeviceListing());
    }

    public static boolean isEmulatorAI() {
        String fingerprint = Build.FINGERPRINT;
        String model = Build.MODEL;
        String manufacturer = Build.MANUFACTURER;
        String brand = Build.BRAND;
        String device = Build.DEVICE;
        String product = Build.PRODUCT;

        if (fingerprint.startsWith("generic") ||
                fingerprint.startsWith("unknown") ||
                model.contains("google_sdk") ||
                model.contains("Emulator") ||
                model.contains("Android SDK built for x86") ||
                manufacturer.contains("Genymotion") ||
                (brand.startsWith("generic") && device.startsWith("generic")) ||
                product.equals("google_sdk"))
        {
            return true;
        }
        return false;
    }

    public static boolean checkQEmuDrivers() {
        String[] knownFiles = {
                "/dev/socket/qemud",
                "/dev/qemu_pipe"
        };
        for (String file : knownFiles) {
            if (new File(file).exists()) {
                return true;
            }
        }
        return false;
    }

    public  static boolean checkEmulatorFiles() {
        String[] paths = {
                "/sys/devices/virtual/misc/qemu_pipe",
                "/sys/devices/virtual/misc/qemud",
                "/dev/socket/qemud",
                "/dev/socket/qemu_pipe",
                "/system/lib/libc_malloc_debug_qemu.so",
                "/system/bin/qemu-props",
                "/dev/qemu_pipe"
        };
        for (String path : paths) {
            if (new File(path).exists()) {
                return true;
            }
        }
        return false;
    }

    // IP Address ->
    public static boolean checkEmulatorIp() {
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements();) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements();) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress()) {
                        String ipAddress = inetAddress.getHostAddress().toString();
                        if (ipAddress.startsWith("10.0.2.") || ipAddress.startsWith("10.0.3.")) {
                            return true;
                        }
                    }
                }
            }
        } catch (SocketException ex)
        {
            // Handle exceptions
        }
        return false;
    }

    public static boolean checkEmulatorTelephony(Context context)
    {
        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
        String networkOperator = tm.getNetworkOperatorName();
        String simOperator = tm.getSimOperatorName();
        if ("Android".equals(networkOperator) || "Android".equals(simOperator)) {
            return true;
        }
        return false;
    }


    public static boolean checkEmulatorHardware()
    {
        int cpuCores = Runtime.getRuntime().availableProcessors();
        String abi = Build.SUPPORTED_ABIS[0];
        if (cpuCores <= 1 || abi.equals("x86") || abi.equals("x86_64")) {
            return true;
        }
        return false;
    }

    public static boolean isRunningOnEmulator(Context context)
    {
        return isEmulatorAI() ||
                checkQEmuDrivers() ||
                checkEmulatorFiles() ||
                checkEmulatorIp() ||
                checkEmulatorTelephony(context) ||
                checkEmulatorHardware();
    }
    public  static boolean isDebuggerAttached()
    {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    public static boolean isDebuggable()
    {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("/proc/self/status"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("TracerPid:")) {
                    int tracerPid = Integer.parseInt(line.split(":")[1].trim());
                    return tracerPid != 0;
                }
            }
            reader.close();
        } catch (IOException e) {
            // Handle exception
        }
        return false;
    }


    public static boolean isDebuggingToolPresent() {
        String[] suspiciousPaths = {
                "/data/local/tmp/frida-server",
                "/data/local/tmp/re.frida.server",
                "/data/local/tmp/frida-server-12.0.8-android-arm",
                "/data/local/tmp/riru",
                "/data/local/tmp/magisk"
        };
        for (String path : suspiciousPaths) {
            if (new File(path).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkfire(Context context)
    {
        if (isDebuggerAttached() || isDebuggable() || isDebuggingToolPresent())
        {
            return true;
        }
        return false;
    }

}

