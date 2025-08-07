import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable{
    private static final long serialVersionUID = 1L;
    private String Username;
    private String StockSymbol;
    private int Quantity;
    private double Price;
    private String Type;
    private LocalDateTime Timestamp;

    public Transaction(String Username, String StockSymbol, int Quantity, double Price, String Type){
        this.Username = Username;
        this.StockSymbol = StockSymbol;
        this.Quantity = Quantity;
        this.Price = Price;
        this.Type = Type;
        this.Timestamp = LocalDateTime.now();
    }

    public String getUsername(){
        return Username;
    }

    public String getStockSymbol(){
        return StockSymbol;
    }

    public int getQuantity(){
        return Quantity;
    }

    public double getPrice(){
        return Price;
    }

    public  String getType(){
        return Type;
    }

    public LocalDateTime getTimestamp(){
        return Timestamp;
    }

    @Override
    public String toString(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s %d shares of %s at $%.2f (Total: $%.2f)",
                Timestamp.format(formatter), Type, Quantity, StockSymbol, Price, (Quantity * Price));
    }
}



