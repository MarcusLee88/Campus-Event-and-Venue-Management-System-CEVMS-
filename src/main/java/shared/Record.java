package shared;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/** One record in the human-readable text store. */
public class Record {
    private final String type;
    private final String id;
    // Field order stays stable when TextStore rewrites the file.
    private final Map<String,String> values = new LinkedHashMap<>();

    public Record(String type) { this(type, UUID.randomUUID().toString()); }
    public Record(String type, String id) { this.type=type; this.id=id; }
    public String type() { return type; }
    public String id() { return id; }
    public String get(String key) { return values.getOrDefault(key, ""); }
    public int number(String key) { return Integer.parseInt(get(key)); }
    public double amount(String key) { return Double.parseDouble(get(key)); }
    public Record set(String key, Object value) { values.put(key, String.valueOf(value)); return this; }
    public Map<String,String> fields() { return new LinkedHashMap<>(values); }
}
