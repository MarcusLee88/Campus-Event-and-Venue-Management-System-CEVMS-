package shared;

/** The five account roles saved in each user record. */
public enum Role {
    EVENT_MANAGER("Event Manager", "EM"),
    EVENT_ORGANISER("Event Organiser", "EO"),
    PARTICIPANT("Participant", "PA"),
    VENUE_OFFICER("Venue Officer", "VO"),
    FINANCE_OFFICER("Finance Officer", "FO");
    private final String label;
    private final String prefix;
    Role(String label, String prefix) { this.label=label; this.prefix=prefix; }
    public String label() { return label; }
    public String prefix() { return prefix; }

    // Match the name displayed by the GUI Builder dropdown to a saved role.
    public static Role fromLabel(String label) {
        for (Role role : values()) {
            if (role.label.equals(label)) return role;
        }
        throw new IllegalArgumentException("Unknown role name");
    }
}
