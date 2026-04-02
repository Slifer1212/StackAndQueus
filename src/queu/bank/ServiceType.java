package queu.bank;

/**
 * Enumerates the types of banking services a customer may request.
 */
public enum ServiceType {

    DEPOSIT("Cash Deposit"),
    WITHDRAWAL("Cash Withdrawal"),
    LOAN_INQUIRY("Loan Inquiry"),
    ACCOUNT_OPENING("Account Opening"),
    GENERAL_INQUIRY("General Inquiry");

    private final String displayName;

    ServiceType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
