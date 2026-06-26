import java.util.*;
import java.io.*;

class Stock {
    private String stockName;
    private int quantity;
    private double buyPrice;

    public Stock(String stockName, int quantity, double buyPrice) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
    }

    public String getStockName() {
        return stockName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBuyPrice() {
        return buyPrice;
    }

    public double getInvestment() {
        return quantity * buyPrice;
    }

    @Override
    public String toString() {
        return stockName + "\t" + quantity + "\t₹" + buyPrice;
    }
}

public class StockTradingPlatform {

    static ArrayList<Stock> portfolio = new ArrayList<>();
    static ArrayList<String> history = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. Buy Stock");
            System.out.println("2. Sell Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Search Stock");
            System.out.println("5. Portfolio Value");
            System.out.println("6. Transaction History");
            System.out.println("7. Save Portfolio");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    buyStock();
                    break;

                case 2:
                    sellStock();
                    break;

                case 3:
                    viewPortfolio();
                    break;

                case 4:
                    searchStock();
                    break;

                case 5:
                    portfolioValue();
                    break;

                case 6:
                    transactionHistory();
                    break;

                case 7:
                    saveData();
                    break;

                case 8:
                    System.out.println("Program Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 8);
    }

    static void buyStock() {

        sc.nextLine();

        System.out.print("Enter Stock Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter Buy Price: ");
        double price = sc.nextDouble();

        portfolio.add(new Stock(name, qty, price));

        history.add("Bought " + qty + " shares of " + name);

        System.out.println("Stock Purchased Successfully.");
    }

    static void sellStock() {

        sc.nextLine();

        System.out.print("Enter Stock Name to Sell: ");
        String name = sc.nextLine();

        boolean found = false;

        Iterator<Stock> iterator = portfolio.iterator();

        while(iterator.hasNext()) {

            Stock s = iterator.next();

            if(s.getStockName().equalsIgnoreCase(name)) {

                iterator.remove();

                history.add("Sold Stock : " + name);

                System.out.println("Stock Sold Successfully.");

                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Stock Not Found.");
        }
    }

    static void viewPortfolio() {

        if(portfolio.isEmpty()) {
            System.out.println("Portfolio Empty.");
            return;
        }

        System.out.println("\nStock\tQty\tPrice");

        for(Stock s : portfolio) {
            System.out.println(s);
        }
    }

    static void searchStock() {

        sc.nextLine();

        System.out.print("Enter Stock Name: ");
        String name = sc.nextLine();

        boolean found = false;

        for(Stock s : portfolio) {

            if(s.getStockName().equalsIgnoreCase(name)) {

                System.out.println("\nStock Found");
                System.out.println("Name : " + s.getStockName());
                System.out.println("Quantity : " + s.getQuantity());
                System.out.println("Price : ₹" + s.getBuyPrice());

                found = true;
                break;
            }
        }

        if(!found) {
            System.out.println("Stock Not Found.");
        }
    }

    static void portfolioValue() {

        double total = 0;

        for(Stock s : portfolio) {
            total += s.getInvestment();
        }

        System.out.println("Total Portfolio Value = ₹" + total);
    }

    static void transactionHistory() {

        if(history.isEmpty()) {
            System.out.println("No Transactions Yet.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for(String h : history) {
            System.out.println(h);
        }
    }

    static void saveData() {

        try {

            FileWriter fw = new FileWriter("PortfolioData.txt");

            for(Stock s : portfolio) {
                fw.write(s.toString() + "\n");
            }

            fw.close();

            System.out.println("Portfolio Saved Successfully.");

        } catch(Exception e) {

            System.out.println("Error Saving Data.");
        }
    }
}