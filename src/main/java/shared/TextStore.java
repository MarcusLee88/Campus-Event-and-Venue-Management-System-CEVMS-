package shared;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Reads and saves all CEVMS records in one UTF-8 .txt file. */
public class TextStore {
    private final Path path;
    private final List<Record> records = new ArrayList<>();

    public TextStore(Path path) throws IOException {
        this.path = path;
        load();
    }

    // Encoding keeps tabs, equals signs, and newlines inside field values safe.
    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private void load() throws IOException {
        if (!Files.exists(path)) return;
        try (java.io.BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            while (line != null) {
                readRecord(line);
                line = reader.readLine();
            }
        }
    }

    private void readRecord(String line) throws IOException {
        if (line.isBlank() || line.startsWith("#")) return;
        // The starter file may use visible \\t separators; saves use real tabs.
        String[] parts = line.replace("\\t", "\t").split("\t", -1);
        if (parts.length < 2) {
            throw new IOException("Invalid data line in " + path);
        }
        Record row = new Record(parts[0], parts[1]);
        for (int i = 2; i < parts.length; i++) {
            int equals = parts[i].indexOf('=');
            if (equals < 1) throw new IOException("Invalid field in " + path);
            row.set(parts[i].substring(0, equals), decode(parts[i].substring(equals + 1)));
        }
        records.add(row);
    }

    public List<Record> all(String type) {
        List<Record> result = new ArrayList<>();
        for (Record row : records) {
            if (row.type().equals(type)) result.add(row);
        }
        return result;
    }

    public Record find(String type, String id) {
        for (Record row : records) {
            if (row.type().equals(type) && row.id().equals(id)) return row;
        }
        throw new IllegalArgumentException(type + " record not found: " + id);
    }

    // IDs are unique within a record type, so policy SP01 and category SP01 can coexist.
    public Record newRecord(String type) {
        String prefix;
        switch (type) {
            case "user": prefix = "US"; break;
            case "policy": prefix = "SP"; break;
            case "venue": prefix = "VE"; break;
            case "event": prefix = "EV"; break;
            case "request": prefix = "VR"; break;
            case "registration": prefix = "RG"; break;
            case "payment": prefix = "PY"; break;
            case "refund": prefix = "RF"; break;
            case "update": prefix = "UP"; break;
            case "feedback": prefix = "FB"; break;
            default: throw new IllegalArgumentException("Unknown record type: " + type);
        }
        return new Record(type, nextId(type, prefix));
    }

    // Category prefixes use the first two letters: Academic AC, Sports SP, etc.
    public Record newCategory(String name) {
        StringBuilder letters = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char letter = name.charAt(i);
            if ((letter >= 'A' && letter <= 'Z') || (letter >= 'a' && letter <= 'z')) {
                letters.append(Character.toUpperCase(letter));
            }
        }
        String prefix = (letters.toString() + "XX").substring(0, 2);
        return new Record("category", nextId("category", prefix));
    }

    public static boolean isDigits(String text) {
        if (text.isEmpty()) return false;
        for (int i = 0; i < text.length(); i++) {
            char digit = text.charAt(i);
            if (digit < '0' || digit > '9') return false;
        }
        return true;
    }

    // Old confirmations may contain letters. Keep them and skip any matching code.
    public String nextConfirmation() {
        List<String> used = new ArrayList<>();
        for (Record row : all("registration")) {
            used.add(row.get("confirmation"));
        }
        int number = 1;
        String code = "CF01";
        while (used.contains(code)) {
            number++;
            code = "CF" + String.format(Locale.ROOT, "%02d", number);
        }
        return code;
    }

    private String nextId(String type, String prefix) {
        int highest = 0;
        for (Record row : records) {
            if (!row.type().equals(type) || !row.id().startsWith(prefix)) continue;
            String suffix = row.id().substring(prefix.length());
            if (isDigits(suffix)) highest = Math.max(highest, Integer.parseInt(suffix));
        }
        return prefix + String.format(Locale.ROOT, "%02d", highest + 1);
    }

    public void add(Record row) {
        for (Record existing : records) {
            if (existing.type().equals(row.type()) && existing.id().equals(row.id())) {
                throw new IllegalArgumentException("Duplicate " + row.type() + " ID: " + row.id());
            }
        }
        records.add(row);
    }

    public void saveAs(Path destination) throws IOException {
        TextStore copy = new TextStore(destination);
        for (Record row : records) {
            copy.add(row);
        }
        copy.save();
    }

    public void save() throws IOException {
        Files.createDirectories(path.toAbsolutePath().getParent());
        List<String> recordTypes = new ArrayList<>(List.of("user", "category", "policy",
                "venue", "event", "request", "registration", "payment", "refund", "update", "feedback"));
        // Include any extra record types already present in the file.
        for (Record row : records) {
            if (!recordTypes.contains(row.type())) {
                recordTypes.add(row.type());
            }
        }

        List<String> lines = new ArrayList<>();
        lines.add("# CEVMS text data | type<TAB>id<TAB>field=value | UTF-8 URL-encoded values");
        for (String type : recordTypes) {
            List<Record> group = all(type);
            if (group.isEmpty()) continue;
            lines.add("");
            lines.add("# " + sectionTitle(type));
            for (Record row : group) {
                String line = row.type() + "\t" + row.id();
                for (String name : row.fieldNames()) {
                    line += "\t" + name + "=" + encode(row.get(name));
                }
                lines.add(line);
            }
        }

        writeFile(lines);
    }

    private void writeFile(List<String> lines) throws IOException {
        // Replace the old file only after the entire new snapshot is written.
        Path temp = Files.createTempFile(path.toAbsolutePath().getParent(), "cevms-", ".tmp");
        try {
            Files.write(temp, lines, StandardCharsets.UTF_8);
            try {
                Files.move(temp, path, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static String sectionTitle(String type) {
        switch (type) {
            case "user": return "Users";
            case "category": return "Categories";
            case "policy": return "Policies";
            case "venue": return "Venues";
            case "event": return "Events";
            case "request": return "Venue Requests";
            case "registration": return "Registrations";
            case "payment": return "Payments";
            case "refund": return "Refunds";
            case "update": return "Event Updates";
            case "feedback": return "Feedback";
            default: return type;
        }
    }
}
