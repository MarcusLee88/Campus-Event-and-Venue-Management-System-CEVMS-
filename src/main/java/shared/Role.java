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
}
