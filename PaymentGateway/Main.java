import java.util.ArrayList;
abstract class Payment {
    private String id;
    private double amount;
    private String status;

    public Payment(String id, double amount) {
        this.id = id;
        this.amount = amount;
        this.status = "PENDING";
    }

    public abstract void pay(); // Polymorphism

    public String getId()     { return id; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public boolean isValid()  { return amount > 0; }
}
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
        if (!isValid())                   { System.out.println("[CreditCard] FAILED - Invalid amount.");            setStatus("FAILED"); return; }
        if (cardNumber.length() != 16)    { System.out.println("[CreditCard] FAILED - Card must be 16 digits.");   setStatus("FAILED"); return; }
        System.out.println("[CreditCard] SUCCESS - $" + getAmount() + " paid by " + holder);
        setStatus("SUCCESS");
    }
}
class UPI extends Payment {
    private String upiId;

    public UPI(String id, double amount, String upiId) {
        super(id, amount);
        this.upiId = upiId;
    }

    @Override
    public void pay() {
        if (!isValid())            { System.out.println("[UPI] FAILED - Invalid amount.");         setStatus("FAILED"); return; }
        if (!upiId.contains("@")) { System.out.println("[UPI] FAILED - UPI ID needs '@'.");       setStatus("FAILED"); return; }
        System.out.println("[UPI] SUCCESS - $" + getAmount() + " paid via " + upiId);
        setStatus("SUCCESS");
    }
}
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
        if (!isValid())               { System.out.println("[NetBanking] FAILED - Invalid amount.");          setStatus("FAILED"); return; }
        if (accountNo.length() < 8)   { System.out.println("[NetBanking] FAILED - Account number too short."); setStatus("FAILED"); return; }
        System.out.println("[NetBanking] SUCCESS - $" + getAmount() + " paid via " + bankName);
        setStatus("SUCCESS");
    }
}

class Gateway {
    private ArrayList<Payment> history = new ArrayList<>();

    public void process(Payment p) {
        p.pay();
        history.add(p);
        System.out.println("   TXN-ID: " + p.getId() + " | Status: " + p.getStatus() + "\n");
    }

    public void showHistory() {
        System.out.println("======= Payment History =======");
        for (Payment p : history)
            System.out.println("ID: " + p.getId() + " | $" + p.getAmount() + " | " + p.getStatus());
        System.out.println("===============================");
    }
}

public class Main {
    public static void main(String[] args) {
        Gateway gw = new Gateway();
        System.out.println("=== Payment Gateway System ===\n");
        gw.process(new CreditCard("P001", 200.0, "1234567890123456", "Alice"));
        gw.process(new UPI("P002", 50.0, "alice@oksbi"));
        gw.process(new NetBanking("P003", 300.0, "HDFC", "ACC987654321"));
        gw.process(new CreditCard("P004", 100.0, "12345", "Bob"));
        gw.process(new UPI("P005", 75.0, "badupiid"));
        gw.process(new UPI("P006", -10.0, "bob@paytm"));
        gw.showHistory();
    }
}
