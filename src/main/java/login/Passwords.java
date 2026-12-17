package login;

import shared.Record;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

// Keep password protection separate from account rules.
final class Passwords {
    // PBKDF2 with a random salt lets us check passwords without storing them as text.
    static String hash(char[] password, String salt) {
        try {
            byte[] saltBytes = Base64.getDecoder().decode(salt);
            PBEKeySpec spec = new PBEKeySpec(password, saltBytes, 120000, 256);
            byte[] result = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
            spec.clearPassword();
            return Base64.getEncoder().encodeToString(result);
        } catch (Exception e) {
            throw new IllegalStateException("Password hashing failed", e);
        }
    }

    // A different random salt is generated whenever a password is set.
    static void setPassword(Record user, char[] password) {
        byte[] saltBytes = new byte[16];
        new SecureRandom().nextBytes(saltBytes);
        String salt = Base64.getEncoder().encodeToString(saltBytes);
        String passwordHash = hash(password, salt);
        user.set("salt", salt);
        user.set("hash", passwordHash);
    }
}
