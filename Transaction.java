public class Transaction {
    private String transactionId;
    private double amount;

    public void execute(String type, double amount) {
        System.out.println(type + " of $" + amount + " processed.");
    }
}
