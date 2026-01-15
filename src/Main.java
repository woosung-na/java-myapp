public class Main {
    public static void main(String[] args) {
        Stock stock1 = new Stock("삼성전자", 80000);
        Stock stock2 = new PreferredStock("LG전자", 60000, 5.0);

        stock1.printInfo();
        stock2.printInfo();
    }
}

class PreferredStock extends Stock {
    private double dividend;

    public PreferredStock(String name, int price, double dividend) {
        super(name, price);
        this.dividend = dividend;
    }

    public double getDividend() {
        return dividend;
    }
}
