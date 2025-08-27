package woori.com.util;

import org.apache.commons.codec.binary.Base64;
import java.security.Key;
import javax.crypto.SecretKey;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.codec.binary.Hex;

public class EncryptAES {

	private static String algorithm = "AES";
	private static byte[] keyValue;
	
	// Performs Encryption
    public static String encrypt(String plainText, String xValue, String cmpIp) 
    {
    	try{
			Key key = generateKey(xValue, cmpIp);
			Cipher chiper = Cipher.getInstance(algorithm);
			chiper.init(Cipher.ENCRYPT_MODE, key);
			byte[] encVal = chiper.doFinal(plainText.getBytes());
			String encryptedValue =  new String(Base64.encodeBase64(encVal)); 
			return encryptedValue;
    	}catch(Exception e){
    		return "false";
    	}
    }

    // Performs decryption
    public static String decrypt(String encryptedText, String xValue, String cmpIp)  
    {
    	try{
			// generate key 
			Key key = generateKey(xValue, cmpIp);
			Cipher chiper = Cipher.getInstance(algorithm);
			chiper.init(Cipher.DECRYPT_MODE, key);
			byte[] decordedValue = Base64.decodeBase64(encryptedText); 
			byte[] decValue = chiper.doFinal(decordedValue);
			String decryptedValue = new String(decValue);
			return decryptedValue;
    	}catch(Exception e){
    		return "false";
    	}
   	}

    //generateKey() is used to generate a secret key for AES algorithm
    private static Key generateKey(String xValue, String cmpIp) throws Exception 
    {
    	xValue = String.format("%s%d%d", xValue, Integer.toHexString(Integer.parseInt(cmpIp)), Integer.toOctalString(Integer.parseInt(cmpIp)));
	 	xValue = xValue.substring(0,16);
    	keyValue = xValue.getBytes();
		Key key = new SecretKeySpec(keyValue, algorithm);
		return key;
    }

   private static String encoding = "UTF-8";

   public static String encryptAES(String valueToEncrypt, String password) throws Exception {
       byte[] preSharedKey = password.getBytes();  
       byte[] iv = password.getBytes();
       byte[] data = valueToEncrypt.getBytes(encoding);
       SecretKey aesKey = new SecretKeySpec(preSharedKey, "AES");              
       Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
       cipher.init(Cipher.ENCRYPT_MODE, aesKey, new IvParameterSpec(iv)); 
       byte[] output = cipher.doFinal(data);       
       String mmm = new String(Hex.encodeHex(output));
       return mmm;
   }
   
   
   public static String decryptAES(String valueToDecrypt,  String password) throws Exception {     

       int len = valueToDecrypt.length();     
       byte[] data = new byte[len / 2];    
       for (int i = 0; i < len; i += 2) {        
           data[i / 2] = (byte) ((Character.digit(valueToDecrypt.charAt(i), 16) << 4) 
                   + Character.digit(valueToDecrypt.charAt(i+1), 16));    
       } 

       byte[] keyBytes = password.getBytes(encoding);
       byte[] ivBytes = keyBytes;
       IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
       SecretKeySpec spec = new SecretKeySpec(keyBytes, "AES");
       Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");     
       cipher.init(Cipher.DECRYPT_MODE, spec, ivSpec);
       data = cipher.doFinal(data);
       return new String(data);

   }
	
}
