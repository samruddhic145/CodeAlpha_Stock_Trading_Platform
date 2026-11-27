# CodeAlpha Stock Trading Platform

Console Java stock-trading simulation with sample prices (not live exchange data or financial advice).

## Features
- Display sample market prices
- Simulate buying and selling shares
- Track cash and holdings, calculate portfolio value
- Simulate price updates and view transaction history
- Validation for quantities, prices, unknown symbols, cash and share balances

## Concepts
Classes and objects, encapsulation, `Map`/`HashMap`/`LinkedHashMap`, `ArrayList`, loops and exception handling.

## Run (Java 8+)
```bash
javac -d out src/Stock.java src/Investor.java src/StockTradingPlatform.java
java -cp out StockTradingPlatform
```

## Structure
```text
CodeAlpha_Stock_Trading_Platform/
├── src/Stock.java
├── src/Investor.java
├── src/StockTradingPlatform.java
├── README.md
└── .gitignore
```

## Suggested tests
1. Display market.
2. Buy 2 TCS shares at INR 3500: cash becomes INR 93000.
3. Portfolio value initially remains INR 100000.
4. Try buying a quantity that exceeds available cash; reject.
5. Try selling more shares than owned; reject.
6. Sell 1 TCS share and check holdings.
7. Update WIPRO simulated price to INR 600 and check valuation.
8. Try a negative price update; reject.
9. Try an unknown symbol.
10. Review transaction history.

## GitHub
Create a public repository named `CodeAlpha_Stock_Trading_Platform`; upload `src`, `README.md`, and `.gitignore` using Add file -> Upload files, and commit.

## Demo video outline
Show the market, buy shares, portfolio, invalid trade, sell, price update and history. Explain this is a simulation using sample data.
