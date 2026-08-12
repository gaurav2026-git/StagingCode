import android.os.Build
import android.os.Environment
import androidx.annotation.RequiresApi
import java.io.File
import java.io.FileWriter
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object LogHelper {

    @RequiresApi(Build.VERSION_CODES.O)
    fun appendLogForXML(fileName: String, tag: String, message: String) {
        try {
            /*val logDir = File(
                Environment.getExternalStorageDirectory(),
                "AadhaarFaceLogs"
            )*/
            val logDir =
                File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    "AadhaarFaceLogs"
                )
            if (!logDir.exists()) {
                logDir.mkdirs()
            }

            val logFile = File(logDir, fileName)
            if (!logFile.exists()) {
                logFile.createNewFile()
            }

            val timestamp =
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))

            val fw = FileWriter(logFile, true)
            fw.append("[$timestamp] [$tag] $message\n")
            fw.flush()
            fw.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}
