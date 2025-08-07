import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Market {
    private Map<String, Stock> availableStocks;
    private Random random;

    public Market(){
        availableStocks = new HashMap<>();
        random = new Random();
        initializeStocks();
    }

    private void initializeStocks(){
        availableStocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 170.00));
        availableStocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 1200.00));
        availableStocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 280.00));
        availableStocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 100.00));
        availableStocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 250.00));
    }

    public Map<String, Stock> getAvailableStocks(){
        return availableStocks;
    }

    public void UpdateMarketPrices(){
        System.out.println("\n___Updating Market Prices___");
        for (Stock stock : availableStocks.values()){
            double volatilePrice = 0.02;
            double change = (random.nextDouble() * 2 * volatilePrice - volatilePrice) * stock.getCurrentPrice();
            double newPrice = stock.getCurrentPrice() + change;
            if (newPrice < 0.1) newPrice = 0.1;
            stock.setCurrentPrice(newPrice);
            System.out.println(String.format("%s: $%.2f -> $%.2f", stock.getSymbol(), stock.getCurrentPrice() - change, newPrice));
        }
        System.out.println("_____________________________\n");
    }

    public Stock getStock(String symbol){
        return availableStocks.get(symbol.toUpperCase());
    }
}
