package financeofficer;

import shared.Account;
import shared.Record;
import shared.Role;

/** Account type and menu sections for the Finance Officer. */
public final class FinanceOfficer extends Account {
    public FinanceOfficer(Record data) { super(data); }
    @Override public Role role() { return Role.FINANCE_OFFICER; }
    @Override public String[] sections() { return new String[]{"Overview","Payments","Refunds","Balances","Event Fees","Profile"}; }
}
