package com.nic.mparivahan.Security;

/**
 * created by aman kaushik
 */


import android.util.Base64;

import org.apache.commons.codec.DecoderException;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;


public class AES {
    private static final String aesEncryptionAlgorithm = "AES";
    private static final byte[] decodeMap = initDecodeMap();
    private static final String cipherTransformation = "AES/ECB/PKCS5Padding";

    public static String encrypt(String input, String key)
    {
        byte[] crypted = null;
        try
        {
            SecretKeySpec skey = new SecretKeySpec(key.getBytes(), aesEncryptionAlgorithm);
            Cipher cipher = Cipher.getInstance(cipherTransformation);
            cipher.init(Cipher.ENCRYPT_MODE, skey);
            crypted = cipher.doFinal(input.getBytes());
        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }

      // return new String(Base64.encodeBase64(crypted));
        return  new String((Base64.encodeToString(crypted,Base64.DEFAULT)));
    }


    //decription for pay tax
    public static String decrypt_pay_tax(String input, String key) throws InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, DecoderException {
        byte[] encryptedData = _parseBase64Binary(input);
        byte[] raw = parseHexBinary(key);
        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] iv = Arrays.copyOfRange(encryptedData, 0, 16);
        byte[] cipherText = Arrays.copyOfRange(encryptedData, 16, encryptedData.length);
        IvParameterSpec iv_specs = new IvParameterSpec(iv);
        cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv_specs);
        byte[] plainTextBytes = cipher.doFinal(cipherText);
        String plainText = new String(plainTextBytes);
        return plainText;
    }


    public static byte[] _parseBase64Binary(String text) {
        int buflen = guessLength(text);
        byte[] out = new byte[buflen];
        int o = 0;
        int len = text.length();
        byte[] quadruplet = new byte[4];
        int q = 0;

        for (int i = 0; i < len; ++i) {
            char ch = text.charAt(i);
            byte v = decodeMap[ch];
            if (v != -1) {
                quadruplet[q++] = v;
            }

            if (q == 4) {
                out[o++] = (byte) (quadruplet[0] << 2 | quadruplet[1] >> 4);
                if (quadruplet[2] != 127) {
                    out[o++] = (byte) (quadruplet[1] << 4 | quadruplet[2] >> 2);
                }

                if (quadruplet[3] != 127) {
                    out[o++] = (byte) (quadruplet[2] << 6 | quadruplet[3]);
                }

                q = 0;
            }
        }

        if (buflen == o) {
            return out;
        } else {
            byte[] nb = new byte[o];
            System.arraycopy(out, 0, nb, 0, o);
            return nb;
        }
    }

    private static int guessLength(String text) {
        int len = text.length();

        int j;
        for (j = len - 1; j >= 0; --j) {
            byte code = decodeMap[text.charAt(j)];
            if (code != 127) {
                if (code == -1) {
                    return text.length() / 4 * 3;
                }
                break;
            }
        }

        ++j;
        int padSize = len - j;
        return padSize > 2 ? text.length() / 4 * 3 : text.length() / 4 * 3 - padSize;
    }


    private static byte[] initDecodeMap() {
        byte[] map = new byte[128];

        int i;
        for (i = 0; i < 128; ++i) {
            map[i] = -1;
        }

        for (i = 65; i <= 90; ++i) {
            map[i] = (byte) (i - 65);
        }

        for (i = 97; i <= 122; ++i) {
            map[i] = (byte) (i - 97 + 26);
        }

        for (i = 48; i <= 57; ++i) {
            map[i] = (byte) (i - 48 + 52);
        }

        map[43] = 62;
        map[47] = 63;
        map[61] = 127;
        return map;
    }


    public static byte[] parseHexBinary(String s) {
        int len = s.length();
        if (len % 2 != 0) {
            throw new IllegalArgumentException("hexBinary needs to be even-length: " + s);
        } else {
            byte[] out = new byte[len / 2];

            for (int i = 0; i < len; i += 2) {
                int h = hexToBin(s.charAt(i));
                int l = hexToBin(s.charAt(i + 1));
                if (h == -1 || l == -1) {
                    throw new IllegalArgumentException("contains illegal character for hexBinary: " + s);
                }

                out[i / 2] = (byte) (h * 16 + l);
            }

            return out;
        }
    }

    private static int hexToBin(char ch) {
        if ('0' <= ch && ch <= '9') {
            return ch - 48;
        } else if ('A' <= ch && ch <= 'F') {
            return ch - 65 + 10;
        } else {
            return 'a' <= ch && ch <= 'f' ? ch - 97 + 10 : -1;
        }
    }


}