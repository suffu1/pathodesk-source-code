package com.thinking.machines.hr.pl.util;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.time.LocalDate;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class LicenseValidator {

    // EXACT SAME SECRET KEY (Jo Generator mein thi)
    private static final String SECRET_KEY = "PathoDeskSecKey!"; 

    // 1. Current PC ka MAC Address nikalne ka method (Same as Generator)
    private static String getSystemMacAddress() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            byte[] mac = network.getHardwareAddress();
            
            if (mac == null) return "UNKNOWN-MAC";
            
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < mac.length; i++) {
                sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERROR-READING-MAC";
        }
    }

    // 2. Main Validation Logic
    public static String validateKey(String encryptedKey) {
        try {
            // Decrypt the key
            SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, keySpec); // DECRYPT MODE ON
            
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedKey));
            String rawPayload = new String(decryptedBytes);
            
            // Payload ko split karna (Separator | ke through)
            // Example format: 00-14-22-01-23-45|2026-09-15|Per Month (30 Days)
            String[] parts = rawPayload.split("\\|");
            
            if(parts.length != 3) {
                return "INVALID_FORMAT";
            }
            
            String licensedMac = parts[0];
            LocalDate expiryDate = LocalDate.parse(parts[1]);
            String planType = parts[2];
            
            // Validation 1: Hardware Binding (Piracy Check)
            String currentMac = getSystemMacAddress();
            if(!currentMac.equals(licensedMac)) {
                return "HARDWARE_MISMATCH"; // Kisi aur PC ki key isme daal di!
            }
            
            // Validation 2: Expiry Check
            LocalDate today = LocalDate.now();
            if(today.isAfter(expiryDate)) {
                return "EXPIRED"; // Plan khatam ho gaya
            }
            
            // Agar sab kuch theek hai
            return "VALID|" + planType + "|" + expiryDate.toString();
            
        } catch (Exception e) {
            // Agar kisi ne key ke sath chhed-chhad ki (tamper kiya)
            return "TAMPERED_KEY"; 
        }
    }
}