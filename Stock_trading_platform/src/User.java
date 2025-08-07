import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable{
    private static final long serialVersionUID = 1L;
    private String Username;
    private double Balance;
    private Map<String, Integer> portfolio;
    private List<Transaction> transactionsHistory;

    public User(String Username, double initialBalance){
        this.Username = Username;
        this.Balance = initialBalance;
        this.portfolio = new HashMap<>();
        this.transactionsHistory = new ArrayList<>();
    }

    public String getUsername(){
        return Username;
    }

    public double getBalance(){
        return Balance;
    }

    public void deposite(double amount){
        if (amount > 0){
            this.Balance += amount;
            System.out.println("Deposited $" + String.format("%.2f", amount) + ". New balance: $" + String.format("%.2f", Balance));
        } else {
            System.out.println("Deposited amount must be positive.");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && this.Balance >= amount){
            this.Balance -= amount;
            System.out.println("Withdraw $" + String.format("%.2f", amount) + ". New balance: $" + String.format("%.2f", Balance));
        } else {
            System.out.println("Invalid withdrawal amount or Insufficient funds. ");
        }
    }

    public Map<String, Integer> getPortfolio(){
        return portfolio;
    }

    public List<Transaction> getTransactionsHistory(){
        return transactionsHistory;
    }

    public  boolean BuyStock(Stock stock, int quantity){
        double price = stock.getCurrentPrice() * quantity;
        if (Balance >= price){
            Balance -= price;
            portfolio.put(stock.getSymbol(), portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);
            transactionsHistory.add(new Transaction(Username, stock.getSymbol(), quantity, stock.getCurrentPrice(), "BUY"));
            System.out.println("Successfully Bought " + quantity + " Shares Of " + stock.getSymbol() + " For $" + String.format("%.2f", price));
            return true;
        } else {
            System.out.println("Insufficient Funds To Buy " + quantity + " Shares Of " + stock.getSymbol() + ". Needed: $" + String.format("%.2f", price) + ", Available: $" + String.format("%.2f", Balance));
            return false;
        }
    }

    public boolean SellStock(Stock stock, int Quantity){
        if(portfolio.containsKey(stock.getSymbol()) && portfolio.get(stock.getSymbol()) >= Quantity){
            double Earning = stock.getCurrentPrice() * Quantity;
            Balance += Earning;
            portfolio.put(stock.getSymbol(), portfolio.get(stock.getSymbol()) - Quantity);
            if (portfolio.get(stock.getSymbol()) == 0){
                portfolio.remove(stock.getSymbol());
            }
            transactionsHistory.add(new Transaction(Username, stock.getSymbol(), Quantity, stock.getCurrentPrice(), "SELL"));
            System.out.println("Successfully Sold " + Quantity + " Shares Of " + stock.getSymbol() + " For $" + String.format("%.2f", Earning));
            return true;
        } else {
            System.out.println("You Do Not Own Enough Shares Of" + stock.getSymbol() + " To Sell " + Quantity + " Shares. ");
            return false;
        }
    }


    public double CalculatePortfolioValue(Map<String, Stock> marketStocks){
        double value = 0;
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()){
            String symbol = entry.getKey();
            int quantity = entry.getValue();
            Stock marketStock = marketStocks.get(symbol);
            if (marketStock != null){
                value += marketStock.getCurrentPrice() * quantity;
            }
        }
        return value;
    }
}
