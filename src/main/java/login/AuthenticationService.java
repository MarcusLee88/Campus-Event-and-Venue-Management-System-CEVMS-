package login;

import shared.Account;
import shared.Record;
import shared.Role;
import shared.SharedDataService;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;

/** Account creation, sign-in, and profile changes shared by all roles. */
public final class AuthenticationService extends SharedDataService {
    public AuthenticationService(SharedDataService shared) {
        super(shared);
    }

    // PBKDF2 with a random salt lets us check passwords without storing them as text.
    private static String hash(char[] password, String salt) {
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

    // Every account created through the application begins as a Participant.
    public Record signup(String name, String email, char[] password) throws IOException {
        name = required(name, "Name");
        email = required(email, "Email").toLowerCase(Locale.ROOT);
        if (password.length < 8) {
            throw new IllegalArgumentException("Password needs at least 8 characters");
        }
        for (Record user : all("user")) {
            if (user.get("email").equals(email)) {
                throw new IllegalArgumentException("Email already exists");
            }
        }

        Record user = store.newRecord("user").set("name", name).set("email", email)
                .set("phone", "").set("role", Role.PARTICIPANT.name()).set("active", true)
                .set("roleId", nextRoleId(Role.PARTICIPANT));
        setPassword(user, password);
        store.add(user);
        save();
        Arrays.fill(password, '\0');
        return user;
    }

    // The saved role selects its Account subclass and dashboard menu.
    public Account login(String email, char[] password) {
        for (Record user : all("user")) {
            boolean correctEmail = user.get("email").equalsIgnoreCase(email.trim());
            boolean active = user.get("active").equals("true");
            if (correctEmail && active && user.get("hash").equals(hash(password, user.get("salt")))) {
                Arrays.fill(password, '\0');
                setCurrent(Account.from(user));
                return current();
            }
        }
        Arrays.fill(password, '\0');
        throw new IllegalArgumentException("Invalid email, password, or inactive account");
    }

    public void changeName(String name) throws IOException {
        saveProfileField("name", required(name, "Name"));
    }

    public void changePhone(String phone) throws IOException {
        saveProfileField("phone", phone.trim());
    }

    private void saveProfileField(String field, String value) throws IOException {
        Record user = signedInUser();
        String oldValue = user.get(field);
        user.set(field, value);
        try {
            save();
        } catch (IOException e) {
            user.set(field, oldValue);
            throw e;
        }
    }

    public void changePassword(char[] currentPassword, char[] newPassword, char[] confirmation)
            throws IOException {
        try {
            Record user = signedInUser();
            if (!user.get("hash").equals(hash(currentPassword, user.get("salt")))) {
                throw new IllegalArgumentException("Current password is incorrect");
            }
            saveNewPassword(user, newPassword, confirmation);
        } finally {
            Arrays.fill(currentPassword, '\0');
            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmation, '\0');
        }
    }

    public void resetPassword(String userId, char[] newPassword, char[] confirmation) throws IOException {
        try {
            role(Role.EVENT_MANAGER);
            saveNewPassword(get("user", userId), newPassword, confirmation);
        } finally {
            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmation, '\0');
        }
    }

    private void saveNewPassword(Record user, char[] newPassword, char[] confirmation) throws IOException {
        if (newPassword.length < 8) {
            throw new IllegalArgumentException("Password needs at least 8 characters");
        }
        if (!Arrays.equals(newPassword, confirmation)) {
            throw new IllegalArgumentException("New passwords do not match");
        }
        String oldSalt = user.get("salt");
        String oldHash = user.get("hash");
        setPassword(user, newPassword);
        try {
            save();
        } catch (IOException e) {
            user.set("salt", oldSalt).set("hash", oldHash);
            throw e;
        }
    }

    private Record signedInUser() {
        if (current() == null) {
            throw new IllegalStateException("Sign in first");
        }
        return current().data();
    }

    private void setPassword(Record user, char[] password) {
        byte[] saltBytes = new byte[16];
        new SecureRandom().nextBytes(saltBytes);
        String salt = Base64.getEncoder().encodeToString(saltBytes);
        String passwordHash = hash(password, salt);
        user.set("salt", salt).set("hash", passwordHash);
    }
}
