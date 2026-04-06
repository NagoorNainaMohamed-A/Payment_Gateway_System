
class CreditCard extends Payment {

    private String cardNumber;
    private String holder;

    public CreditCard(String id, double amount, String cardNumber, String holder) {
        super(id, amount);
        this.cardNumber = cardNumber;
        this.holder = holder;
    }

    @Override
    public void pay() {
        if (!isValid()) {
            System.out.println("[CreditCard] FAILED - Invalid amount.");
            setStatus("FAILED");
            return;
        }
        if (cardNumber.length() != 16) {
            System.out.println("[CreditCard] FAILED - Card number must be 16 digits.");
            setStatus("FAILED");
            return;
        }
        System.out.println("[CreditCard] SUCCESS - $" + getAmount() + " paid by " + holder);
        setStatus("SUCCESS");
    }
}
