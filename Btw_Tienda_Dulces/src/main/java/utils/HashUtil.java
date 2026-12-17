package utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class HashUtil {
    private static final SecureRandom RANDOM = new SecureRandom();

    // Genera un salt aleatorio en Base64 para guardarlo en la BBDD
    public static String generarSalt() {
        byte[] saltBytes = new byte[16];
        RANDOM.nextBytes(saltBytes);
        return Base64.getEncoder().encodeToString(saltBytes);
    }
    // Calcula el hash SHA-256 de (salt + password)
    public static String hashearPassword(String passwordPlano, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt.getBytes(StandardCharsets.UTF_8));
            byte[] digest = md.digest(passwordPlano.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }
    // Verifica el login comparando hashes de forma segura
    public static boolean verificarPassword(String passwordPlano, String salt, String hashGuardado) {
        if (passwordPlano == null || salt == null || hashGuardado == null) {
            return false;
        }
        String hashCalculado = hashearPassword(passwordPlano, salt);
        return MessageDigest.isEqual(
                hashCalculado.getBytes(StandardCharsets.UTF_8),
                hashGuardado.getBytes(StandardCharsets.UTF_8)
        );
    }
}
