import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    int id;
    double currentBalance;
    List<Transaction> transactions = new ArrayList<>();
    List<OwnedStock> ownedStocks = new ArrayList<>();

    public Portfolio(int id, double currentBalance) {
        this.id = id;
        this.currentBalance = currentBalance;
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }
}


