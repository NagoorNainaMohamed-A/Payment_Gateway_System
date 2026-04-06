
class UPI extends Payment {
    private String upiId;
    public UPI(String id, double amount, String upiId) {
        super(id, amount);
        this.upiId = upiId;
    }
    @Override
    public void pay() {
        if (!isValid()) {
            System.out.println("[UPI] FAILED - Invalid amount.");
            setStatus("FAILED");
            return;
        }
        if (!upiId.contains("@")) {
            System.out.println("[UPI] FAILED - UPI ID must contain '@'.");
            setStatus("FAILED");
            return;
        }
        System.out.println("[UPI] SUCCESS - $" + getAmount() + " paid via " + upiId);
        setStatus("SUCCESS");
    }
}
