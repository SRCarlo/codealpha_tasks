import java.util.*;

class Portfolio {
    double balance = 10000.0;
    HashMap<String, Integer> holdings = new HashMap<>();

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (cost <= balance) {
            balance -= cost;
            holdings.put(stock.name, holdings.getOrDefault(stock.name, 0) + qty);
            System.out.println("Bought " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void sellStock(Stock stock, int qty) {
        if (holdings.containsKey(stock.name) && holdings.get(stock.name) >= qty) {
            double earnings = stock.price * qty;
            balance += earnings;
            holdings.put(stock.name, holdings.get(stock.name) - qty);
            System.out.println("Sold " + qty + " shares of " + stock.name);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void displayPortfolio() {
        System.out.println("\nYour Portfolio:");
        for (String s : holdings.keySet()) {
            System.out.println(s + ": " + holdings.get(s) + " shares");
        }
        System.out.println("Available Balance: ₹" + balance);
    }
}
