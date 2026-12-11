package shared;

/** The five account roles saved in each user record. */
public enum Role {
    EVENT_MANAGER("Event Manager"), EVENT_ORGANISER("Event Organiser"), PARTICIPANT("Participant"), VENUE_OFFICER("Venue Officer"), FINANCE_OFFICER("Finance Officer");
    private final String label;
    Role(String label) { this.label=label; }
    public String label() { return label; }
}
