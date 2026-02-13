import java.time.LocalDateTime;

public class StockPriceHistory {
    int id;
    String stockSymbol;
    double price;
    LocalDateTime timestamp;

    public StockPriceHistory(int id, String stockSymbol, double price, LocalDateTime timestamp) {
        this.id = id;
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.timestamp = timestamp;
    }
}

