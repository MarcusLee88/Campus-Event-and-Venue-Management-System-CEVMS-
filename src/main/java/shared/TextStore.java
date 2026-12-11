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
        for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            if (line.isBlank() || line.startsWith("#")) continue;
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
    }

    public synchronized List<Record> all(String type) {
        List<Record> result = new ArrayList<>();
        for (Record row : records) {
            if (row.type().equals(type)) result.add(row);
        }
        return result;
    }

    public synchronized Record find(String type, String id) {
        for (Record row : records) {
            if (row.type().equals(type) && row.id().equals(id)) return row;
        }
        throw new IllegalArgumentException(type + " record not found: " + id);
    }

    // IDs are unique within a record type, so policy SP01 and category SP01 can coexist.
    public synchronized Record newRecord(String type) {
        String prefix = switch (type) {
            case "user" -> "US";
            case "policy" -> "SP";
            case "venue" -> "VE";
            case "event" -> "EV";
            case "request" -> "VR";
            case "registration" -> "RG";
            case "payment" -> "PY";
            case "refund" -> "RF";
            case "update" -> "UP";
            case "feedback" -> "FB";
            default -> throw new IllegalArgumentException("Unknown record type: " + type);
        };
        return new Record(type, nextId(type, prefix));
    }

    // Category prefixes use the first two letters: Academic AC, Sports SP, etc.
    public synchronized Record newCategory(String name) {
        String letters = name.replaceAll("[^A-Za-z]", "").toUpperCase(Locale.ROOT);
        String prefix = (letters + "XX").substring(0, 2);
        return new Record("category", nextId("category", prefix));
    }

    private String nextId(String type, String prefix) {
        int highest = 0;
        for (Record row : records) {
            if (!row.type().equals(type) || !row.id().startsWith(prefix)) continue;
            String suffix = row.id().substring(prefix.length());
            if (suffix.matches("[0-9]+")) highest = Math.max(highest, Integer.parseInt(suffix));
        }
        return prefix + String.format(Locale.ROOT, "%02d", highest + 1);
    }

    public synchronized void add(Record row) {
        for (Record existing : records) {
            if (existing.type().equals(row.type()) && existing.id().equals(row.id())) {
                throw new IllegalArgumentException("Duplicate " + row.type() + " ID: " + row.id());
            }
        }
        records.add(row);
    }

    public synchronized void save() throws IOException {
        Files.createDirectories(path.toAbsolutePath().getParent());
        List<String> lines = new ArrayList<>();
        lines.add("# CEVMS text data | type<TAB>id<TAB>field=value | UTF-8 URL-encoded values");
        for (Record row : records) {
            StringBuilder line = new StringBuilder(row.type()).append('\t').append(row.id());
            row.fields().forEach((key, value) -> line.append('\t').append(key)
                    .append('=').append(encode(value)));
            lines.add(line.toString());
        }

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
}
