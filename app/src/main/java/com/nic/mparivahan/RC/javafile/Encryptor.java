package com.nic.mparivahan.RC.javafile;

import android.content.Context;
import android.util.Log;

import com.nic.mparivahan.DB.DatabaseHelper;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

public class Encryptor {
	private static final String ENCRYPT_ALGO = "AES/GCM/NoPadding";

	private static final int TAG_LENGTH_BIT = 128;
	private static final int IV_LENGTH_BYTE = 12;
	private static final int SALT_LENGTH_BYTE = 16;
	private static final Charset UTF_8 = StandardCharsets.UTF_8;


	static Encryptor encryptor = null;
	Context context;


	public static String encrypt(byte[] pText, String key) {
		byte[] salt = CryptoUtils.getRandomNonce(SALT_LENGTH_BYTE);
		byte[] iv = CryptoUtils.getRandomNonce(IV_LENGTH_BYTE);
		try {
			SecretKey aesKey = CryptoUtils.getAESKey(key.toCharArray(), salt);
			Cipher cipher = Cipher.getInstance(ENCRYPT_ALGO);
			cipher.init(Cipher.ENCRYPT_MODE, aesKey, new GCMParameterSpec(TAG_LENGTH_BIT, iv));
			byte[] cipherText = cipher.doFinal(pText);
			byte[] cipherTextWithIvSalt = ByteBuffer.allocate(iv.length + salt.length + cipherText.length).put(iv)
					.put(salt).put(cipherText).array();

			return Base64.getEncoder().encodeToString(cipherTextWithIvSalt);
		}
		catch (Exception s)
		{
		}
		return "";
	}

	public static String decrypt(String cText, String key) {

		try {
		byte[] decode = Base64.getDecoder().decode(cText.getBytes(UTF_8));
		ByteBuffer bb = ByteBuffer.wrap(decode);
		byte[] iv = new byte[IV_LENGTH_BYTE];
		bb.get(iv);
		byte[] salt = new byte[SALT_LENGTH_BYTE];
		bb.get(salt);
		byte[] cipherText = new byte[bb.remaining()];
		bb.get(cipherText);
			SecretKey aesKey = CryptoUtils.getAESKey(key.toCharArray(), salt);
			Cipher cipher = Cipher.getInstance(ENCRYPT_ALGO);
			cipher.init(Cipher.DECRYPT_MODE, aesKey, new GCMParameterSpec(TAG_LENGTH_BIT, iv));
			byte[] plainText = cipher.doFinal(cipherText);

			Log.e("plainText",new String(plainText, UTF_8));

			return new String(plainText, UTF_8);
		} catch (Exception s)
		{
			System.out.println(s.fillInStackTrace());

		}
		return "";
	}

	public static String generateKey() {

		KeyGenerator keyGenerator;
		SecretKey key = null;
		try {
			keyGenerator = KeyGenerator.getInstance("AES");
			keyGenerator.init(256);
			key = keyGenerator.generateKey();

			byte[] data = key.getEncoded();
			return Base64.getEncoder().encodeToString(data);
//			return key;
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
		}
		return "";
	}

	

}
