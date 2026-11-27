import java.util.HashMap;
import java.util.Map;
public class Investor {
    private final String name; private double cashBalance; private final Map<String,Integer> holdings=new HashMap<>();
    public Investor(String name,double balance){if(name==null||name.trim().isEmpty()||!Double.isFinite(balance)||balance<0)throw new IllegalArgumentException("Invalid investor or starting balance.");this.name=name.trim();cashBalance=balance;}
    public String getName(){return name;} public double getCashBalance(){return cashBalance;} public Map<String,Integer> getHoldings(){return new HashMap<>(holdings);} public int getShares(String symbol){return holdings.getOrDefault(symbol.toUpperCase(),0);}
    public void buy(Stock stock,int qty){if(qty<=0)throw new IllegalArgumentException("Quantity must be greater than zero.");double cost=stock.getPrice()*qty;if(cost>cashBalance)throw new IllegalArgumentException("Insufficient cash balance.");cashBalance-=cost;holdings.put(stock.getSymbol(),getShares(stock.getSymbol())+qty);}
    public void sell(Stock stock,int qty){if(qty<=0)throw new IllegalArgumentException("Quantity must be greater than zero.");int owned=getShares(stock.getSymbol());if(qty>owned)throw new IllegalArgumentException("Not enough shares to sell.");cashBalance+=stock.getPrice()*qty;int remain=owned-qty;if(remain==0)holdings.remove(stock.getSymbol());else holdings.put(stock.getSymbol(),remain);}
    public double getPortfolioValue(Map<String,Stock> market){double value=cashBalance;for(Map.Entry<String,Integer> e:holdings.entrySet()){Stock s=market.get(e.getKey());if(s!=null)value+=s.getPrice()*e.getValue();}return value;}
}
