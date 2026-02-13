import java.util.ArrayList;
import java.util.List;

public class Stock {
    String symbol;
    String name;
    double currentPrice;
    String currentState;
    List<StockPriceHistory> priceHistory = new ArrayList<>();

    public Stock(String symbol, String name, double currentPrice, String currentState) {
        this.symbol = symbol;
        this.name = name;
        this.currentPrice = currentPrice;
        this.currentState = currentState;
    }
}

