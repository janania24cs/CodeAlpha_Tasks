import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class StockMarket {

    Map<String, Integer> stockPrices = new HashMap<>();
    Map<String, Integer> holdings = new HashMap<>();
    int investment = 0;

    StockMarket() {
        stockPrices.put("TCS", 3500);
        stockPrices.put("INFY", 1500);
        stockPrices.put("WIPRO", 500);
    }

    void showMarket() {
        System.out.println("\n--- Stock Market ---");
        for (String stock : stockPrices.keySet()) {
            System.out.println(stock + " : Rs." + stockPrices.get(stock));
        }
    }

    void buyStock(String name, int qty) {
        int price = stockPrices.get(name);
        holdings.put(name, holdings.getOrDefault(name, 0) + qty);
        investment += price * qty;
        System.out.println("Bought " + qty + " shares of " + name);
    }

    void sellStock(String name, int qty) {
        if (holdings.containsKey(name) && holdings.get(name) >= qty) {
            int price = stockPrices.get(name);
            holdings.put(name, holdings.get(name) - qty);
            investment -= price * qty;
            System.out.println("Sold " + qty + " shares of " + name);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        for (String stock : holdings.keySet()) {
            System.out.println(stock + " : " + holdings.get(stock) + " shares");
        }
        System.out.println("Total Investment: Rs." + investment);
    }

    // ✅ MAIN METHOD IS HERE
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StockMarket market = new StockMarket();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    market.showMarket();
                    break;

                case 2:
                    market.showMarket();
                    System.out.print("Enter stock name: ");
                    String buy = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    if (market.stockPrices.containsKey(buy)) {
                        market.buyStock(buy, buyQty);
                    } else {
                        System.out.println("Invalid stock!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock name: ");
                    String sell = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    if (market.stockPrices.containsKey(sell)) {
                        market.sellStock(sell, sellQty);
                    } else {
                        System.out.println("Invalid stock!");
                    }
                    break;

                case 4:
                    market.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for trading!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}