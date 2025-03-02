package HelperClasses;

import java.nio.charset.StandardCharsets;
import java.security.*;

public class sha256 {
    protected static String encrypt(String input) {
       String shasum = "";
        try {
        MessageDigest crypt = MessageDigest.getInstance("SHA-256");
        shasum =
            bytesToHex(
            crypt.digest(input.getBytes(StandardCharsets.UTF_8))
            );
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        return shasum;
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
