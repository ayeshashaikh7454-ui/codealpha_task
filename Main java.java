
import java.util.*;

// Stock class
class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

// Portfolio class
class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();

    void buy(String symbol, int qty) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + qty);
    }

    void sell(String symbol, int qty) {
        if (!holdings.containsKey(symbol)) {
            System.out.println("You don't own this stock.");
            return;
        }

        int current = holdings.get(symbol);
        if (current <= qty) {
            holdings.remove(symbol);
        } else {
            holdings.put(symbol, current - qty);
        }
    }

    void show() {
        if (holdings.isEmpty()) {
            System.out.println("Portfolio is empty.");
        } else {
            System.out.println("Your Portfolio:");
            for (String s : holdings.keySet()) {
                System.out.println(s + " : " + holdings.get(s));
            }
        }
    }
}

// User class
class User {
    double balance;
    Portfolio portfolio = new Portfolio();

    User(double balance) {
        this.balance = balance;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock[] market = {
            new Stock("AAPL", 150),
            new Stock("GOOG", 2800),
            new Stock("TSLA", 700)
        };

        User user = new User(10000);

        while (true) {
            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Stock s : market) {
                        System.out.println(s.symbol + " - $" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    for (Stock s : market) {
                        if (s.symbol.equals(buySymbol)) {
                            double total = s.price * buyQty;
                            if (user.balance >= total) {
                                user.balance -= total;
                                user.portfolio.buy(buySymbol, buyQty);
                                System.out.println("Stock purchased successfully!");
                            } else {
                                System.out.println("Insufficient balance.");
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    for (Stock s : market) {
                        if (s.symbol.equals(sellSymbol)) {
                            user.balance += s.price * sellQty;
                            user.portfolio.sell(sellSymbol, sellQty);
                            System.out.println("Stock sold successfully!");
                        }
                    }
                    break;

                case 4:
                    user.portfolio.show();
                    System.out.println("Current Balance: $" + user.balance);
                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
