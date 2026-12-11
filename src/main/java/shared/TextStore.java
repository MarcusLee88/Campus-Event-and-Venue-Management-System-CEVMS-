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

    public synchronized void add(Record row) {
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
