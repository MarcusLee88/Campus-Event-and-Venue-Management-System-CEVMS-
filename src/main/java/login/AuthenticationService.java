package login;

import shared.Account;
import shared.Record;
import shared.Role;
import shared.SharedDataService;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/** Account creation, sign-in, and profile changes shared by all roles. */
public final class AuthenticationService extends SharedDataService {
    public AuthenticationService(SharedDataService shared) {
        super(shared);
    }

    // Every signup starts with the Participant role.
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

        Record user = store.newRecord("user");
        user.set("name", name);
        user.set("email", email);
        user.set("phone", "");
        user.set("role", Role.PARTICIPANT.name());
        user.set("active", true);
        user.set("roleId", nextRoleId(Role.PARTICIPANT));
        Passwords.setPassword(user, password);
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
            if (correctEmail && active && user.get("hash").equals(Passwords.hash(password, user.get("salt")))) {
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
            if (!user.get("hash").equals(Passwords.hash(currentPassword, user.get("salt")))) {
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
        Passwords.setPassword(user, newPassword);
        try {
            save();
        } catch (IOException e) {
            user.set("salt", oldSalt);
            user.set("hash", oldHash);
            throw e;
        }
    }

    private Record signedInUser() {
        if (current() == null) {
            throw new IllegalStateException("Sign in first");
        }
        return current().data();
    }

}
