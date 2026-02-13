import java.time.LocalDateTime;

public class Transaction {
   private int id;
   private int portfolioId;
     private String stockSymbol;
    String type;
    int quantity;
    double pricePerShare;
    double totalAmount;
    double fee;
    LocalDateTime timestamp;

    public Transaction(int id, int portfolioId, String stockSymbol, String type, int quantity,
                       double pricePerShare, double fee, LocalDateTime timestamp) {
        this.id = id;
        this.portfolioId = portfolioId;
        this.stockSymbol = stockSymbol;
        this.type = type;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
        this.fee = fee;
        this.totalAmount = (quantity * pricePerShare) + fee;
        this.timestamp = timestamp;
    }
}

