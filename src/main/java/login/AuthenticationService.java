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

    // Only the first manager or an existing manager may create staff accounts.
    public synchronized Record createUser(String name, String email, char[] password, Role role)
            throws IOException {
        if (!needsFirstManager()) {
            role(Role.EVENT_MANAGER);
        } else if (role != Role.EVENT_MANAGER) {
            throw new IllegalStateException("First account must be an Event Manager");
        }
        return newUser(name, email, password, role);
    }

    // Participants may sign up on the login screen after the first manager exists.
    public synchronized Record signup(String name, String email, char[] password)
            throws IOException {
        if (needsFirstManager()) {
            throw new IllegalStateException("Create the first Event Manager first");
        }
        return newUser(name, email, password, Role.PARTICIPANT);
    }

    private Record newUser(String name, String email, char[] password, Role role)
            throws IOException {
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

        byte[] saltBytes = new byte[16];
        new SecureRandom().nextBytes(saltBytes);
        String salt = Base64.getEncoder().encodeToString(saltBytes);
        Record user = new Record("user").set("name", name).set("email", email)
                .set("phone", "").set("role", role.name()).set("active", true)
                .set("salt", salt).set("hash", hash(password, salt));
        store.add(user);
        save();
        Arrays.fill(password, '\0');
        return user;
    }

    // The saved role selects its Account subclass and dashboard menu.
    public synchronized Account login(String email, char[] password) {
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

    public synchronized void profile(String name, String phone) throws IOException {
        if (current() == null) {
            throw new IllegalStateException("Sign in first");
        }
        current().data().set("name", required(name, "Name")).set("phone", phone.trim());
        save();
    }
}
