package shared;

import java.util.ArrayList;

/** One line of the text file. Each type has its own set of named fields. */
public class Record {
    private final String type;
    private final String id;
    private final ArrayList<Field> fields = new ArrayList<>();

    public Record(String type, String id) {
        this.type = type;
        this.id = id;
    }

    public String type() {
        return type;
    }

    public String id() {
        return id;
    }

    public String get(String name) {
        for (Field field : fields) {
            if (field.name.equals(name)) return field.value;
        }
        return "";
    }

    public int number(String name) {
        return Integer.parseInt(get(name));
    }

    public double amount(String name) {
        return Double.parseDouble(get(name));
    }

    // Update an existing field in place so saving keeps the original order.
    public void set(String name, Object value) {
        for (Field field : fields) {
            if (field.name.equals(name)) {
                field.value = String.valueOf(value);
                return;
            }
        }
        fields.add(new Field(name, String.valueOf(value)));
    }

    public ArrayList<String> fieldNames() {
        ArrayList<String> names = new ArrayList<>();
        for (Field field : fields) {
            names.add(field.name);
        }
        return names;
    }

    // Keep an independent copy before changing account details.
    public void copyFieldsFrom(Record source) {
        if (source == this) return;
        fields.clear();
        for (Field field : source.fields) {
            fields.add(new Field(field.name, field.value));
        }
    }
}
