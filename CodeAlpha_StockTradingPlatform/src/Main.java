public class Main {
    public static void main(String[] args) {
        Stock tcs = new Stock("TCS", 3500);
        Stock infosys = new Stock("Infosys", 1600);

        Portfolio pf = new Portfolio();
        pf.buyStock(tcs, 2);
        pf.buyStock(infosys, 3);
        pf.sellStock(tcs, 1);
        pf.displayPortfolio();
    }
}