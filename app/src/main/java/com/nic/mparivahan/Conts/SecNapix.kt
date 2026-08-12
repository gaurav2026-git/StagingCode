package com.nic.mparivahan.Conts


import android.util.Log
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Security.SecurityNexGen
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.bouncycastle.util.encoders.Base64
import java.io.UnsupportedEncodingException
import java.security.InvalidKeyException
import java.security.NoSuchAlgorithmException
import javax.crypto.*
import java.security.Security
import java.util.Base64.getDecoder
import javax.crypto.spec.SecretKeySpec

class SecNapix
{
    companion object
    {
        var Key = String(android.util.Base64.decode(APIController.getInstance().napixKeyUser, android.util.Base64.DEFAULT))
        fun encrypt(strToEncrypt: String): String?
        {
            Security.addProvider(BouncyCastleProvider())
            var keyBytes: ByteArray
            try
            {
                var key = Key
                keyBytes = key.toByteArray(charset("UTF8"))
                val skey = SecretKeySpec(keyBytes, "AES")
                val input = strToEncrypt.toByteArray(charset("UTF8"))

                synchronized(Cipher::class.java) {
                    val cipher = Cipher.getInstance("AES/ECB/PKCS7Padding")
                    cipher.init(Cipher.ENCRYPT_MODE, skey)
                    val cipherText = ByteArray(cipher.getOutputSize(input.size))
                    var ctLength = cipher.update(
                        input, 0, input.size,
                        cipherText, 0)
                    ctLength += cipher.doFinal(cipherText, ctLength)
                  //  return String(Base64.encode(String(Base64.encode(cipherText)).toByteArray()))
                    return String(String(Base64.encode(cipherText)).toByteArray())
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


        fun decryptWithAES(strToDecrypt: String?): HashMap<String,String>
        {
            var encUser = HashMap<String,String>()
            Security.addProvider(BouncyCastleProvider())
            var keyBytes: ByteArray
           // Log.e("DecResponse-->",strToDecrypt.toString())
            try
            {
                val KeyParam = Key
               // Log.e("KeyParam-->",KeyParam.toString())
                keyBytes = KeyParam.toByteArray(charset("UTF8"))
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
                   Log.e("DecResponsetestProdution-->", decryptedString.toString())
                    encUser.put("KEY",decryptedString.trim { it <= ' ' })
                    return encUser
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
                encUser.put("KEY"," ")
            }
            catch (uee: UnsupportedEncodingException)
            {
                encUser.put("KEY"," ")
                uee.printStackTrace()
            } catch (ibse: IllegalBlockSizeException) {
                encUser.put("KEY"," ")
                ibse.printStackTrace()
            } catch (bpe: BadPaddingException) {
                encUser.put("KEY"," ")
                bpe.printStackTrace()
            } catch (ike: InvalidKeyException) {
                encUser.put("KEY"," ")
                ike.printStackTrace()
            } catch (nspe: NoSuchPaddingException) {
                encUser.put("KEY"," ")
                nspe.printStackTrace()
            } catch (nsae: NoSuchAlgorithmException) {
                encUser.put("KEY"," ")
                nsae.printStackTrace()
            } catch (e: ShortBufferException) {
                encUser.put("KEY"," ")
                e.printStackTrace()
            }
            return encUser
        }
    }
}