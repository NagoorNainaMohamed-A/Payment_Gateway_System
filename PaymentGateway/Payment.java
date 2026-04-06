
abstract class Payment {
    private String id;
    private double amount;
    private String status;
    public Payment(String id, double amount) {
        this.id = id;
        this.amount = amount;
        this.status = "PENDING";
    }
    public abstract void pay();
    public String getId()     { return id; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public boolean isValid() { return amount > 0; }
}
