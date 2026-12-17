package shared;

// A name=value pair in cevms.txt, for example capacity=100.
class Field {
    final String name;
    String value;

    Field(String name, String value) {
        this.name = name;
        this.value = value;
    }
}
