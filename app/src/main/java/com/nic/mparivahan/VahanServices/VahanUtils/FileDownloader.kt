package com.nic.mparivahan.VahanServices.VahanUtils

import java.io.*
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL

public class FileDownloader  {

    private val MEGABYTE = 1024 * 1024
    companion object {
        fun downloadFile(fileUrl: String?, directory: File?) {
            try {
                val url = URL(fileUrl)
                val urlConnection: HttpURLConnection = url.openConnection() as HttpURLConnection
                //urlConnection.setRequestMethod("GET");
                //urlConnection.setDoOutput(true);
                urlConnection.connect()
                val inputStream: InputStream = urlConnection.inputStream
                val fileOutputStream = FileOutputStream(directory)
                val totalSize: Int = urlConnection.contentLength
                val buffer = ByteArray(1024 * 1024)
                var bufferLength = 0
                while (inputStream.read(buffer).also { bufferLength = it } > 0) {
                    fileOutputStream.write(buffer, 0, bufferLength)
                }
                fileOutputStream.close()
            } catch (e: FileNotFoundException) {
                e.printStackTrace()
            } catch (e: MalformedURLException) {
                e.printStackTrace()
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
    }

}