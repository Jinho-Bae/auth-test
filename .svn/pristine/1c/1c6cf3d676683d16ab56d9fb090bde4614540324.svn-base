package woori.com.util;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.MessageDigest;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EncryptoUtil {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(EncryptoUtil.class);
    
 	private static byte[] seeds = { 83, 70, 40, 28, 90, 96, 82, 56, 77, 78, 85, 77, 34, 28, 30, 29 };

 	public static final byte[] ivBytes = { 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 };
    
 	public static byte[] loadKey() {
 		byte[] raw = new byte[seeds.length];
 		for (int i=0; i < seeds.length; i++) {
 			raw[i] = (byte)(seeds[i] + (i / 3 * 10));
 		}
 		return raw;
 	}

 	public static String assemblingKey(byte[] raw) {
 		try {
 			StringBuilder strbuf = new StringBuilder();
 			for (int i=8; i < 12; i++) {// 3
 				strbuf.append((char)raw[i]);
 			}
 			for (int i=4; i < 8; i++) {// 2
 				strbuf.append((char)raw[i]);
 			}
 			for (int i=12; i < 16; i++) {// 4
 				strbuf.append((char)raw[i]);
 			}
 			for (int i=0; i < 4; i++) {// 1
 				strbuf.append((char)raw[i]);
 			}
 			return strbuf.toString();
 		} catch (Throwable ex) {
 			try {
 				return new String(raw, "utf8");
 			} catch (UnsupportedEncodingException ex2) {
 				return new String(raw);
 			}
 		}
 	}

 	
	//암호화
 	public static String encrypt(String str, String key) throws UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException{
 		String secretKey = key.substring(0, 16); //32byte 이하는 에러발생
 		byte[] textBytes = str.getBytes("UTF-8");
 
		AlgorithmParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		SecretKeySpec newKey = new SecretKeySpec(secretKey.getBytes("UTF-8"), "AES");
		Cipher cipher = null;
		cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		cipher.init(Cipher.ENCRYPT_MODE, newKey, ivSpec);
		return Base64.encodeBase64String(cipher.doFinal(textBytes));
	}
     
	//복호화
	public static String decrypt(String str, String key) throws UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException{
		String secretKey = key.substring(0, 16);
		byte[] textBytes = Base64.decodeBase64(str); //에러 방지를 위해 Base64로 인코딩 처리.
		AlgorithmParameterSpec ivSpec = new IvParameterSpec(ivBytes);
		SecretKeySpec newKey = new SecretKeySpec(secretKey.getBytes("UTF-8"), "AES");
		Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		cipher.init(Cipher.DECRYPT_MODE, newKey, ivSpec);
		return new String(cipher.doFinal(textBytes), "UTF-8");
	}
	

	
	public static String encSHA256(String text) {
		StringBuffer buf = new StringBuffer();
		MessageDigest mDigest;
		
		try {
			
			mDigest = MessageDigest.getInstance("SHA-256");
			mDigest.update(text.getBytes());
			
			byte[] msgStr = mDigest.digest();
			for(int i=0; i<msgStr.length; i++) {
				byte tmpStrByte = msgStr[i];
				String tmpEncTxt = Integer.toString((tmpStrByte & 0xff) + 0x100, 16).substring(1);
				
				buf.append(tmpEncTxt);
			}
			
		}catch(NoSuchAlgorithmException e) {
			LOGGER.error("NoSuchAlgorithmException Occured", e);
		}
		
		return buf.toString();
	}
     
}
