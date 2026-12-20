package basics;
/*
Independent Exercise #3 — Stock Portfolio Summary
Location: java-fundamentals/src/main/java/basics/

Class name: StockPortfolioSummary

Today's exercise will reinforce any weaknesses/mistakes we identified during our knowledge check,
particularly loops in reverse order.

Requirements.

Create a program that:
1. Reads the investor's full name using Scanner.
2. Reads the investor's available cash balance.
3. Creates an array containing five stock symbols.
4. Uses a forward for loop to display each stock.
5. Uses a backward for loop to display the stocks in reverse order.
6. Displays the cash balance with two decimal places.
Stock symbols
String[] stocks = {"NVDA", "AMD", "MSFT", "GOOG", "AAPL"};

Sample input
Ash Algabsani
3500.50

Expected output
===== STOCK PORTFOLIO =====

Investor: Ash Algabsani
Available Cash: $3500.50

Stocks in original order:
NVDA
AMD
MSFT
GOOG
AAPL

Stocks in reverse order:
AAPL
GOOG
MSFT
AMD
NVDA

===========================

Rules
- Use Scanner for both inputs.
- Use BigDecimal for the cash balance.
- Use printf() for monetary formatting.
- Use the same array for both loops.
- Use .length instead of hardcoded loop boundaries.
- No additional arrays.
- Include the blank lines.
- Use meaningful camelCase variable names.
- Write the program independently from memory.
Before you start coding
Ask yourself these three questions for each loop:
- Where do I start?
- When do I continue?
- Which direction do I move?
Exercise created by: ChatGPT
Solution written and solved by: Ash Algabsani
 */
import java.util.Scanner;
import java.math.BigDecimal;

public class StockPortfolioSummary {
    public static void main(String[] args){
        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        // Asking user to input their full name
        String fullName = sc.nextLine();

        // Asking user to input their available balance
        BigDecimal balance = sc.nextBigDecimal();

        // Creating an array containing the five stock symbols
        String[] stocks = {"NVDA", "AMD", "MSFT", "GOOG", "AAPL"};

        // for loop stocks in original order
        String stocksInOrder = "";
        for (int i = 0; i <= stocks.length -1; i++) {
            stocksInOrder += stocks[i] + "\n";
        }
        // For loop stocks in reverse order
        String stocksInReverse = "";
        for (int i = stocks.length -1; i >= 0; i--) {
            stocksInReverse += stocks[i] + "\n";
        }
        // Displaying output
        System.out.println("===== STOCK PORTFOLIO =====");
        System.out.println();
        System.out.printf("Investor: %s%nAvailable Cash: $%.2f%n", fullName, balance);
        System.out.println();
        System.out.printf("Stocks in original order:%n%s", stocksInOrder);
        System.out.println();
        System.out.printf("Stocks in reverse order:%n%s", stocksInReverse);
        System.out.println();
        System.out.println("===========================");

        // closing the scanner
        sc.close();
    }
}
