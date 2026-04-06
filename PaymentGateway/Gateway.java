import java.util.ArrayList;
class Gateway {

    private ArrayList<Payment> history = new ArrayList<>();

    public void process(Payment p) {
        p.pay();
        history.add(p);
        System.out.println("   ID: " + p.getId() + " | Status: " + p.getStatus() + "\n");
    }

    public void showHistory() {
        System.out.println("===== Payment History =====");
        for (Payment p : history) {
            System.out.println("ID: " + p.getId() + " | Amount: $" + p.getAmount() + " | Status: " + p.getStatus());
        }
        System.out.println("===========================");
    }
}
