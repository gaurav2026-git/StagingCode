package com.nic.mparivahan.Security


import android.util.Log
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Welcome.ObjectRefer
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.bouncycastle.util.encoders.Base64
import java.io.UnsupportedEncodingException
import java.security.InvalidKeyException
import java.security.NoSuchAlgorithmException
import java.security.Security
import javax.crypto.*
import javax.crypto.spec.SecretKeySpec


class SecurityNexGen
{
    companion object
    {
        var incKey = APIController.getInstance().auth
        fun encrypt(strToEncrypt: String, stock: String): String?
        {
            Security.addProvider(BouncyCastleProvider())
            var keyBytes: ByteArray
            try
            {
                var valString = ""
                var valHash: HashMap<String,String> =  ObjectRefer(stock).getValidateParam()
                valString = valHash.get(APIController.getInstance().const).toString()
                keyBytes = valString.toByteArray(charset("UTF8"))
                val skey = SecretKeySpec(keyBytes, "AES")
                val input = strToEncrypt.toByteArray(charset("UTF8"))
                synchronized(Cipher::class.java)
                {
                    val cipher = Cipher.getInstance("AES/ECB/PKCS7Padding")
                    cipher.init(Cipher.ENCRYPT_MODE, skey)
                    val cipherText = ByteArray(cipher.getOutputSize(input.size))
                    var ctLength = cipher.update(
                            input, 0, input.size,
                            cipherText, 0
                    )
                    ctLength += cipher.doFinal(cipherText, ctLength)
                    return String(Base64.encode(String(Base64.encode(cipherText)).toByteArray()))
                }
            } catch (uee: UnsupportedEncodingException) {
                uee.printStackTrace()
            } catch (ibse: IllegalBlockSizeException) {
                ibse.printStackTrace()
            } catch (bpe: BadPaddingException) {
                bpe.printStackTrace()
            } catch (ike: InvalidKeyException) {
                ike.printStackTrace()
            } catch (nspe: NoSuchPaddingException) {
                nspe.printStackTrace()
            } catch (nsae: NoSuchAlgorithmException) {
                nsae.printStackTrace()
            } catch (e: ShortBufferException) {
                e.printStackTrace()
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return "Error"
        }


        fun decryptWithAES(stock: String, strToDecrypt: String?): String? {
            Security.addProvider(BouncyCastleProvider())
            var keyBytes: ByteArray
            try
            {
                var valString = ""
                var valHash: HashMap<String,String> =  ObjectRefer(stock).getValidateParam()
                valString = valHash.get(APIController.getInstance().const).toString()
                keyBytes = valString.toByteArray(charset("UTF8"))
                val skey = SecretKeySpec(keyBytes, "AES")
                val input = org.bouncycastle.util.encoders.Base64
                        .decode(strToDecrypt?.trim { it <= ' ' }?.toByteArray(charset("UTF8")))
                synchronized(Cipher::class.java) {
                    val cipher = Cipher.getInstance("AES/ECB/PKCS7Padding")
                    cipher.init(Cipher.DECRYPT_MODE, skey)
                    val plainText = ByteArray(cipher.getOutputSize(input.size))
                    var ptLength = cipher.update(input, 0, input.size, plainText, 0)
                    ptLength += cipher.doFinal(plainText, ptLength)
                    val decryptedString = String(plainText)
              //  Log.e("DecResponse-->", decryptedString.toString())
                    return decryptedString.trim { it <= ' ' }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } catch (uee: UnsupportedEncodingException) {
                uee.printStackTrace()
            } catch (ibse: IllegalBlockSizeException) {
                ibse.printStackTrace()
            } catch (bpe: BadPaddingException) {
                bpe.printStackTrace()
            } catch (ike: InvalidKeyException) {
                ike.printStackTrace()
            } catch (nspe: NoSuchPaddingException) {
                nspe.printStackTrace()
            } catch (nsae: NoSuchAlgorithmException) {
                nsae.printStackTrace()
            } catch (e: ShortBufferException) {
                e.printStackTrace()
            }

            return null
        }
    }
}