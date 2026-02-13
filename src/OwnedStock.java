public class OwnedStock {
    int id;
    int portfolioId;
    String stockSymbol;
    int numberOfShares;

    public OwnedStock(int id, int portfolioId, String stockSymbol, int numberOfShares) {
        this.id = id;
        this.portfolioId = portfolioId;
        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;
    }
}

