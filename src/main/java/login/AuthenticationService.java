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
        user.set("password", new String(password));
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
            if (correctEmail && active && !user.get("password").isEmpty()
                    && user.get("password").equals(new String(password))) {
                Arrays.fill(password, '\0');
                setCurrent(Account.from(user));
                return current();
            }
        }
        Arrays.fill(password, '\0');
        throw new IllegalArgumentException("Invalid email, password, or inactive account");
    }

    public void changeName(String name) throws IOException {
        saveField(signedInUser(), "name", required(name, "Name"));
    }

    public void changePhone(String phone) throws IOException {
        saveField(signedInUser(), "phone", phone.trim());
    }

    private void saveField(Record user, String field, String value) throws IOException {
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
            if (!user.get("password").equals(new String(currentPassword))) {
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
        saveField(user, "password", new String(newPassword));
    }

    private Record signedInUser() {
        if (current() == null) {
            throw new IllegalStateException("Sign in first");
        }
        return current().data();
    }

}
