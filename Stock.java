public class Stock {
    private final String symbol, companyName;
    private double price;
    public Stock(String symbol, String companyName, double price) {
        if (symbol == null || symbol.trim().isEmpty() || companyName == null || companyName.trim().isEmpty()) throw new IllegalArgumentException("Symbol and company name are required.");
        validatePrice(price); this.symbol=symbol.trim().toUpperCase(); this.companyName=companyName.trim(); this.price=price;
    }
    private void validatePrice(double p) { if (!Double.isFinite(p) || p<=0) throw new IllegalArgumentException("Price must be a positive number."); }
    public String getSymbol(){return symbol;} public String getCompanyName(){return companyName;} public double getPrice(){return price;}
    public void updatePrice(double p){validatePrice(p);price=p;}
}
