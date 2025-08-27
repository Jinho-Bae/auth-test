package woori.com.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;

import woori.userslog.service.UsersLogServiceVO;

public class CommonUtil {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(CommonUtil.class);

	//암호화
	private static String encoding = "UTF-8";
    private static String defaultKey = "!insight.woorifg"; 
    
	@Autowired
	public static void setDisposition(String filename, HttpServletRequest request, HttpServletResponse response) throws IOException {
		String browser = getBrowser(request);

		String dispositionPrefix = "attachment; filename=";
		String encodedFilename = null;

		if ("MSIE".equals(browser)) {
			encodedFilename = URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
		} else if ("Trident".equals(browser)) { // IE11 문자열 깨짐 방지
			encodedFilename = URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
		} else if ("Firefox".equals(browser)) {
			encodedFilename = String.format("\"%s\"", new String(filename.getBytes("UTF-8"), "8859_1"));
		} else if ("Opera".equals(browser)) {
			encodedFilename = String.format("\"%s\"", new String(filename.getBytes("UTF-8"), "8859_1"));
		} else if ("Chrome".equals(browser)) {
			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < filename.length(); i++) {
				char c = filename.charAt(i);
				if (c > '~') {
					sb.append(URLEncoder.encode(String.valueOf(c), "UTF-8"));
				} else {
					sb.append(c);
				}
			}
			encodedFilename = sb.toString();
		} else {
			throw new IOException("Not supported browser");
		}

		response.setHeader("Content-Disposition", dispositionPrefix + encodedFilename);

		if ("Opera".equals(browser)) {
			response.setContentType("application/octet-stream;charset=UTF-8");
		}
	}

	private static String getBrowser(HttpServletRequest request) {
		String header = request.getHeader("User-Agent");
		if (header.indexOf("MSIE") > -1) {
			return "MSIE";
		} else if (header.indexOf("Trident") > -1) { // IE11 문자열 깨짐 방지
			return "Trident";
		} else if (header.indexOf("Chrome") > -1) {
			return "Chrome";
		} else if (header.indexOf("Opera") > -1) {
			return "Opera";
		}
		return "Firefox";
	}

	public static String getEncryptionKey(String xValue, String cmpIp) {
        try {
           String key = xValue + Integer.toHexString(Integer.parseInt(cmpIp)) + Integer.toOctalString(Integer.parseInt(cmpIp));
           key = key.substring(0,16);
           return key;

        } catch (Exception ex) {
           return defaultKey;
        }
	}
	
	public static String encryptAES(String valueToEncrypt, String encryptionKey) throws Exception {
        byte[] preSharedKey = encryptionKey.getBytes(); 
        byte[] iv = encryptionKey.getBytes();
        byte[] data = valueToEncrypt.getBytes(encoding);
        SecretKey aesKey = new SecretKeySpec(preSharedKey, "AES");             
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, aesKey, new IvParameterSpec(iv));
        byte[] output = cipher.doFinal(data);      
        String encryptedText = new String(Hex.encodeHex(output));
        return encryptedText;
	}

	public static String decryptAES(String valueToDecrypt,  String encryptionKey) throws Exception {    
        int len = valueToDecrypt.length();    
        byte[] data = new byte[len / 2];   
        for (int i = 0; i < len; i += 2) {       
           data[i / 2] = (byte) ((Character.digit(valueToDecrypt.charAt(i), 16) << 4) + Character.digit(valueToDecrypt.charAt(i+1), 16));   
        }
        byte[] keyBytes = encryptionKey.getBytes(encoding);
        byte[] ivBytes = keyBytes;
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
        SecretKeySpec spec = new SecretKeySpec(keyBytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");    
        cipher.init(Cipher.DECRYPT_MODE, spec, ivSpec);
        byte[] output = cipher.doFinal(data);
        String decryptedText = new String(output);
        return decryptedText;
	}

 
	public static String decodeName(String value ) {
        String rtn = "" ;
        try {
           if(value.startsWith("=?UTF-8?B?")){
              String base64Value = value.substring(10,value.indexOf("?=") );
              byte[] decodedValue = Base64.decodeBase64(base64Value.getBytes());
              String decodedString = new String( decodedValue, "UTF-8" );
              rtn = decodedString;
           }
        } catch(Exception e){
           return "false";
        }
        return rtn ;
  	}	
	
}
