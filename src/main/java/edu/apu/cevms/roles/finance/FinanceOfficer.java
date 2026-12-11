package edu.apu.cevms.roles.finance;

import edu.apu.cevms.Account;
import edu.apu.cevms.Record;
import edu.apu.cevms.Role;

public final class FinanceOfficer extends Account {
    public FinanceOfficer(Record data) { super(data); }
    @Override public Role role() { return Role.FINANCE_OFFICER; }
    @Override public String[] sections() { return new String[]{"Overview","Payments","Refunds","Balances","Event Fees"}; }
}
