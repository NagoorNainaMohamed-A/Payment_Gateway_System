// Inheritance + Polymorphism
class NetBanking extends Payment {

    private String bankName;
    private String accountNo;

    public NetBanking(String id, double amount, String bankName, String accountNo) {
        super(id, amount);
        this.bankName = bankName;
        this.accountNo = accountNo;
    }

    @Override
    public void pay() {
        if (!isValid()) {
            System.out.println("[NetBanking] FAILED - Invalid amount.");
            setStatus("FAILED");
            return;
        }
        if (accountNo.length() < 8) {
            System.out.println("[NetBanking] FAILED - Account number too short.");
            setStatus("FAILED");
            return;
        }
        System.out.println("[NetBanking] SUCCESS - $" + getAmount() + " paid via " + bankName);
        setStatus("SUCCESS");
    }
}
