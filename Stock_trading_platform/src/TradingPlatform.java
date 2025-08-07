import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class TradingPlatform {
    private Map<String, User> users;
    private Market market;
    private User currentUser;
    private Scanner scanner;

    public  TradingPlatform(){
        users = PortfolioManager.loadUser_Data();
        market = new Market();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args){
        TradingPlatform platform = new TradingPlatform();
        platform.run();
    }

    public void run(){
        System.out.println("Welcome To Our Stock Trading Platform!");

        while (true){
            if(currentUser == null){
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private void showLoginMenu(){
        System.out.println("---\nLogin and Register---");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.println("Enter Your Choice: ");

        try{
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    login_User();
                    break;
                case 2:
                    register_User();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    PortfolioManager.SaveUser_Data(users);
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice. Please Try Again...");
            }
        } catch (InputMismatchException e){
            System.out.println("Invalid Choice. Please Try Again...");
            scanner.nextLine();
        }
    }

    private void login_User(){
        System.out.println("Enter Your Username: ");
        String username = scanner.nextLine();
        if(users.containsKey(username)){
            currentUser = users.get(username);
            System.out.println("Welcome Back, " + username + "!");
        } else {
            System.out.println("User Not Found. Please Register Or Try Again...");
        }
    }

    private void register_User(){
        System.out.println("Enter The New Username: ");
        String username = scanner.nextLine();
        if(users.containsKey(username)){
            System.out.println("Username Already Taken. Please Choose A Different One...");
        } else {
            System.out.println("Enter The Initial Balance For : ");
            try{
                double initialBalance = scanner.nextDouble();
                scanner.nextLine();
                if(initialBalance >= 0){
                    User newUser = new User(username, initialBalance);
                    users.put(username, newUser);
                    System.out.println("User " + username + " Registered Successfull With Initial Balance Of $" + String.format("%.2f", initialBalance));
                } else {
                    System.out.println("Invalid Initial Balance. Please Try Again...");
                }
            } catch (InputMismatchException e){
                System.out.println("Invalid Input For Balance. Please Enter A Correct Number and try Again...");
                scanner.nextLine();
            }
        }
    }

    private void showMainMenu(){
        System.out.println("\n___Main Menu___");
        System.out.println("Current User: " + currentUser.getUsername() + " | Balance: $" + String.format("%2f", currentUser.getBalance()));
        System.out.println("1. View Market Data");
        System.out.println("2. Buy Stock");
        System.out.println("3. Sell Stock");
        System.out.println("4. View Portfolio");
        System.out.println("5. View Transactions");
        System.out.println("6. Update Market Prices");
        System.out.println("7. Logout... ");
        System.out.println("8. Exit Platform...");
        System.out.println("Enter your choice: ");

        try{
            int Choice = scanner.nextInt();
            scanner.nextLine();

            switch(Choice){
                case 1:
                    view_Market_Data();
                    break;
                case 2:
                    buy_Stock();
                    break;
                case 3:
                    sell_Stock();
                    break;
                case 4:
                    view_Portfolio();
                    break;
                case 5:
                    view_Transactions_History();
                    break;
                case 6:
                    market.UpdateMarketPrices();
                    break;
                case 7:
                    currentUser = null;
                    System.out.println("Logged Out Successfully...");
                    break;
                case 8:
                    System.out.println("Exit Trading Platform...");
                    PortfolioManager.SaveUser_Data(users);
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice. Please Try Again Later...");
            }
        } catch (InputMismatchException e){
            System.out.println("Invalid choice. Please Try Again Later...");
            scanner.nextLine();
        }
    }

    private void view_Market_Data(){
        System.out.println("\n___Current Market Data___");
        if (market.getAvailableStocks().isEmpty()){
            System.out.println("No Stocks Available At The Moment.");
            return;
        }
        System.out.printf("%-10s %-20s %10s\n", "Symbol", "Name", "Price");
        System.out.println("------------------------------------------");
        for (Stock stock : market.getAvailableStocks().values()){
            System.out.printf("%-10s %-20s $%.2f\n", stock.getSymbol(), stock.getName(), stock.getCurrentPrice());
        }
        System.out.println("------------------------------------------");
    }

    private void buy_Stock(){
        System.out.println("Enter The Stock Symbol To Buy: ");
        String Symbol = scanner.nextLine().toUpperCase();
        Stock stock_to_buy = market.getStock(Symbol);

        if (stock_to_buy == null){
            System.out.println("Stock With Symbol " + Symbol + " Not Found.");
            return;
        }

        System.out.println("Enter The Quantity to Buy: ");
        try{
            int Quantity = scanner.nextInt();
            scanner.nextLine();

            if(Quantity <= 0){
                System.out.println("Quantity Must Be Positive.");
                return;
            }

            currentUser.BuyStock(stock_to_buy, Quantity);
        } catch (InputMismatchException e){
            System.out.println("Invalid Input for Quantity. Please Enter A Number And Try Again...");
            scanner.nextLine();
        }
    }

    private void sell_Stock(){
        System.out.println("Enter The Stock Symbol To Sell: ");
        String Symbol = scanner.nextLine().toUpperCase();
        Stock stock_to_sell = market.getStock(Symbol);

        if(stock_to_sell == null){
            System.out.println("Stock With Symbol " + Symbol + " Not Found in market.");
            return;
        }

        if(!currentUser.getPortfolio().containsKey(Symbol) || currentUser.getPortfolio().get(Symbol) == 0){
            System.out.println("You Do Not Own Any Shares Of " + Symbol + ".");
            return;
        }

        System.out.println("Enter The Quantity To Sell (you own " + currentUser.getPortfolio().get(Symbol) + "): ");
        try{
            int Quantity = scanner.nextInt();
            scanner.nextLine();

            if (Quantity <= 0){
                System.out.println("Quantity Must Be Positive.");
                return;
            }

            currentUser.SellStock(stock_to_sell, Quantity);
        } catch (InputMismatchException e){
            System.out.println("Invalid Input for Quantity. Please Enter A Number And Try Again...");
            scanner.nextLine();
        }
    }

    private void view_Portfolio(){
        System.out.println("\n___View Current Portfolio for " + currentUser.getUsername() + "___");
        System.out.println("Current Balance: $: " + String.format("%.2f", currentUser.getBalance()));

        if(currentUser.getPortfolio().isEmpty()){
            System.out.println("Your Portfolio Is Empty.");
        } else {
            System.out.printf("%-10s %-10s %-10s %-10\n", "Symbol", "Shares", "Current Price", "Total Value");
            System.out.println("______________________________________________________________________");
            double total_Portfolio_Value = 0;
            for (Map.Entry<String, Integer> entry : currentUser.getPortfolio().entrySet()){
                String Symbol = entry.getKey();
                int Quantity = entry.getValue();
                Stock Market_Stock = market.getStock(Symbol);
                if (Market_Stock != null){
                    double Current_Price = Market_Stock.getCurrentPrice();
                    double total_Value_For_Stock = Current_Price * Quantity;
                    total_Portfolio_Value += total_Value_For_Stock;
                    System.out.printf("%-10s %-10d $%-9.2f $%-9.2f", Symbol, Quantity, Current_Price, total_Value_For_Stock);
                }
            }

            System.out.println("______________________________________________________________________");
            System.out.println("Total Portfolio Value: $" + String.format("%.2f", total_Portfolio_Value));
            System.out.println("Net Worth (Balance + Portfolio Value): $" + String.format("%.2f", currentUser.getBalance() + total_Portfolio_Value));
        }
    }

    private void view_Transactions_History(){
        System.out.println("\n___Transactions History For " + currentUser.getUsername() + "___");
        if(currentUser.getTransactionsHistory().isEmpty()){
            System.out.println("No Transactions History Found.");
        } else {
            for (Transaction transaction : currentUser.getTransactionsHistory()){
                System.out.println(transaction);
            }
        }
    }
}
