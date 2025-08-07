import java.io.Serializable;

public class Stock implements Serializable{
    private static final long serialVersionUID = 1L;
    private String Symbol;
    private String Name;
    private double CurrentPrice;

    public Stock(String Symbol, String Name, double CurrentPrice){
        this.Symbol = Symbol;
        this.Name = Name;
        this.CurrentPrice = CurrentPrice;
    }

    public String getSymbol(){
        return Symbol;
    }

    public String getName(){
        return Name;
    }

    public double getCurrentPrice(){
        return CurrentPrice;
    }

    public void setCurrentPrice(double CurrentPrice){
        this.CurrentPrice = CurrentPrice;
    }

    @Override
    public String toString(){
        return String.format("%s (%s) - $%.2f", Name, Symbol, CurrentPrice);
    }
}
