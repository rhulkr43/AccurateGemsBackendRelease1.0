package ASE;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

public class ASEEncriptionAlogorithm {

	
	public static void main(String arg) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		String text="Rahul";
		KeyGenerator keyGen=KeyGenerator.getInstance("AES");
		keyGen.init(128);
		SecretKey secretkey=keyGen.generateKey();
		Cipher encryptCipher=Cipher.getInstance("AES");
		encryptCipher.init(Cipher.DECRYPT_MODE, secretkey);
		byte[] encryptedBytes=encryptCipher.doFinal(text.getBytes());
		
	}
}
