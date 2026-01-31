package com.credentek.fantailp.common;

import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class Utils {

	protected static Logger log = LogManager.getLogger("Utils");

	public static String safeString(Object obj) {
		try {
			if (obj != null) {
				return String.valueOf(obj);
			} else {
				return "";
			}
		} catch (Exception e) {
			log.error("ERROR : Utils.safeString", e);
			return "";
		}

	}

	public static long safeLong(Object obj) {

		try {
			if (obj != null) {
				return Long.parseLong(String.valueOf(obj));
			} else {
				return 0;
			}
		} catch (Exception e) {
			log.error("ERROR : Utils.safeLong", e);
			return 0;
		}
	}

	public static double safeDouble(Object obj) {

		try {
			if (obj != null) {
				return Double.parseDouble(String.valueOf(obj));
			} else {
				return 0;
			}
		} catch (Exception e) {
			log.error("ERROR : Utils.safeDouble ", e);
			return 0;
		}
	}

	public static Date stringToDate(String inpDate, String pattern) {

		Date date1 = null;
		try {
			date1 = new SimpleDateFormat(pattern).parse(inpDate);
		} catch (ParseException e) {
			log.error("ParseException", e);
		} catch (Exception e) {
			log.error("Exception", e);
		} catch (Throwable e) {
			log.error("Throwable", e);
		}
		return date1;
	}

	/*
	 * Function Author : Date : 02-01-2023 Function Name : getJsonData Input :
	 * String Output : JSON object Definition : convert I/P String to JSon Object.
	 */
	public static JSONObject getJsonData(String Rawdata) {
		JSONObject jsonObject = null;
		try {
			jsonObject = new JSONObject(Rawdata);
		} catch (JSONException err) {
			log.error("Error", err.toString());
		}
		return jsonObject;

	}

	public static String convertDateFormat(Date origDate, String targetFormat) {
		String targetDate = null;
		try {
			DateFormat formatter = new SimpleDateFormat(targetFormat);
			targetDate = formatter.format(origDate);
		} catch (Exception pe) {
			log.error("Error", pe);
		}
		return targetDate;
	}

	public static Date AddDay(Date date, int p_numberOfDays) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.HOUR_OF_DAY, 24 * p_numberOfDays);
			date = calendar.getTime();
		} catch (Exception e) {
			log.error(e);
		}
		return date;
	}

	public static Date AddMonths(Date date, int numberOfMonths) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MONTH, numberOfMonths);
			date = calendar.getTime();
		} catch (Exception e) {
			log.error("Exception :" + e);
		}
		return date;
	}

	public static Date AddMinutes(Date date, int numberOfMinute) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.MINUTE, numberOfMinute);
			date = calendar.getTime();

		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		return date;
	}

	public static Date AddYears(Date date, int numberOfYears) {

		try {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.add(Calendar.YEAR, numberOfYears);
			date = calendar.getTime();

		} catch (Exception e) {
			log.error("Exception :" + e);
		}

		return date;
	}

	public static String getMessageDigest(String agentKey) {
		MessageDigest md = null;
		try {
			md = MessageDigest.getInstance("SHA-256");
			byte[] key = md.digest(agentKey.getBytes(StandardCharsets.ISO_8859_1));
			return new String(key, StandardCharsets.ISO_8859_1);
		} catch (Exception e) {
			log.error("Exp:", e);
			return "ERROR";
		}
	}
	
	public static String decryptString(String inputStr, long inputStrLength,  String outputStr, long outputStrLength, String secretKey) {
		Cipher dcipher = null;  
		String outputString = outputStr; /**/
//		outputStrLength = 0; /**/
		byte[] l_encKey = new byte[inputStr.length()];
		int l_encKeyLen = 0;
		String l_buf = null;
		int l_encChar = 0;
		if(inputStr == null || inputStr.length() < 8)
		{
			return " ";
		}

		for(int cnt=0; cnt < inputStrLength; cnt= cnt+8)
		{
			l_buf = inputStr.substring(cnt, cnt + 8);
			l_encChar = (int) Long.parseLong(l_buf,16); // Base16 conversion
			l_encKey[l_encKeyLen] = (byte) l_encChar;
			l_encKeyLen ++;
		}

		byte[] ivBytes = new byte[16];	// automatically array is initialized to 0 so no need for specific initialization
		IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);

		SecretKey key = new SecretKeySpec(secretKey.getBytes(StandardCharsets.ISO_8859_1), "AES");;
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
			outputString =  new String(utf8,StandardCharsets.ISO_8859_1);
		} catch (IllegalBlockSizeException e) {
			log.error("IllegalBlockSizeException: ", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("BadPaddingException: ", e);
			return "ERROR";
		}
		return outputString;
	}
}