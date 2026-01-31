package com.credentek.fantailp.common;

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CryptAPI {
	
	private static final Logger log=LoggerFactory.getLogger(CryptAPI.class);
	
	public String decryptString(String p_inStr, long p_inStrLen,  String p_outStr, long p_outStrLen, String p_secreteKey)
	{
		Cipher dcipher = null;  
		p_outStr = null;
		p_outStrLen = 0;
		byte[] l_encKey = new byte[p_inStr.length()];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;
		if(p_inStr == null || p_inStr.length() < 8)
		{
			return " ";
		}

		for(int cnt=0; cnt < p_inStrLen; cnt= cnt+8)
		{
			l_buf = p_inStr.substring(cnt, cnt + 8);
			l_encChar = (int) Long.parseLong(l_buf,16); // Base16 conversion
			l_encKey[l_encKeyLen] = (byte) l_encChar;
			l_encKeyLen ++;
		}

		byte[] ivBytes = new byte[16];	// automatically array is initialized to 0 so no need for specific initialization
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

		SecretKey key = new SecretKeySpec(p_secreteKey.getBytes(StandardCharsets.ISO_8859_1), "AES");
		try {
			dcipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		} catch (NoSuchAlgorithmException e1) {
			log.error("", e1);
		} catch (NoSuchPaddingException e1) {
			log.error("", e1);
		}
		try {
			dcipher.init(Cipher.DECRYPT_MODE, key,ivSpec);
		} catch (InvalidAlgorithmParameterException e) {
			log.error("", e);
		}catch (InvalidKeyException e) {
			log.error("", e);
			return "ERROR";
		}

		byte[] utf8;
		try {
			utf8 = dcipher.doFinal(l_encKey, 0, l_encKeyLen);
			p_outStr =  new String(utf8,StandardCharsets.ISO_8859_1);
		} catch (IllegalBlockSizeException e) {
			log.error("IllegalBlockSizeException: ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("BadPaddingException: ", e);
			return "ERROR";
		}
		return p_outStr;
	}
	
	public String getMessageDigest(String p_key) {
		MessageDigest md = null;
		try {
			md = MessageDigest.getInstance("SHA-256");
			byte[] key = md.digest(p_key.getBytes(StandardCharsets.ISO_8859_1));
			return new String(key, StandardCharsets.ISO_8859_1);
		} catch (Exception e) {
			log.error("Exp:", e);
			return "ERROR";
		}
	}


}
