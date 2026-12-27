package basics;

/*
Independent Exercise #4 — Trading Risk Calculator

You're developing a risk management feature for a trading platform
that helps traders determine their potential profit and loss
before entering a trade.

File name: TradingRiskCalculator.java

Begin:
*/

import java.util.Locale;
import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class TradingRiskCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        // Asking the trader for their input
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();

        System.out.print("Enter your account balance: $");
        if (!sc.hasNextBigDecimal()) {
            System.out.println("Enter a numeric account balance.");
            return;
        }

        BigDecimal dayStartingBalance = sc.nextBigDecimal();

        if (dayStartingBalance.signum() <= 0) {
            System.out.println("Account balance must be greater than zero.");
            return;
        }

        System.out.print("Enter risk percentage (5 for 5%): ");
        if (!sc.hasNextBigDecimal()) {
            System.out.println("Enter a numeric percentage without the percent sign.");
            return;
        }

        BigDecimal riskPercentageInput = sc.nextBigDecimal();
        sc.nextLine();

        if (riskPercentageInput.signum() <= 0 ||
                riskPercentageInput.compareTo(new BigDecimal("100")) > 0) {
            System.out.println("Risk percentage must be greater than 0 and at most 100.");
            return;
        }

        System.out.print("Enter risk-to-reward ratio (e.g., 1:2.5): ");
        String riskToRewardRatioInput = sc.nextLine().trim();

        System.out.print("Enter ticker (NQ, ES, GC, YM, CL): ");
        String tradedTicker = sc.nextLine().trim().toLowerCase(Locale.ROOT);

        System.out.print("Enter stop loss in points: ");
        if (!sc.hasNextBigDecimal()) {
            System.out.println("Enter a numeric stop loss.");
            return;
        }

        BigDecimal stopLossPoints = sc.nextBigDecimal();
        sc.nextLine();

        System.out.print("Are you trading a Standard or Micro ticker? ");
        String tickerSize = sc.nextLine().trim().toLowerCase(Locale.ROOT);

        // Set the tick size and dollar value per point for each contract type
        BigDecimal tickSize;
        BigDecimal standardPointValue;
        BigDecimal microPointValue;

        if (tradedTicker.equals("nq")) {
            tickSize = new BigDecimal("0.25");
            standardPointValue = new BigDecimal("20");
            microPointValue = new BigDecimal("2");
        } else if (tradedTicker.equals("es")) {
            tickSize = new BigDecimal("0.25");
            standardPointValue = new BigDecimal("50");
            microPointValue = new BigDecimal("5");
        } else if (tradedTicker.equals("gc")) {
            tickSize = new BigDecimal("0.10");
            standardPointValue = new BigDecimal("100");
            microPointValue = new BigDecimal("10");
        } else if (tradedTicker.equals("ym")) {
            tickSize = new BigDecimal("1.00");
            standardPointValue = new BigDecimal("5");
            microPointValue = new BigDecimal("0.50");
        } else if (tradedTicker.equals("cl")) {
            tickSize = new BigDecimal("0.01");
            standardPointValue = new BigDecimal("1000");
            microPointValue = new BigDecimal("100");
        } else {
            System.out.println("Unsupported ticker. Coming Soon!");
            return;
        }

        // Convert the risk percentage into a decimal for calculations
        BigDecimal riskDecimal = riskPercentageInput.movePointLeft(2);

        // Calculate the maximum dollar amount the trader is willing to risk
        BigDecimal riskBudget = dayStartingBalance.multiply(riskDecimal);

        // Validate that the stop loss represents a positive number of whole ticks
        boolean isNonPositiveStopLoss = stopLossPoints.signum() <= 0;
        boolean hasFractionalTicks = stopLossPoints.remainder(tickSize).signum() != 0;

        if (isNonPositiveStopLoss || hasFractionalTicks) {
            System.out.println("Stop loss must be a positive multiple of " + tickSize + " points.");
            return;
        }

        // Convert the stop-loss distance from points to ticks
        BigDecimal riskInTicks = stopLossPoints.divide(tickSize);

        // Calculate the risk per standard and micro contract
        BigDecimal riskPerStandardContract = stopLossPoints.multiply(standardPointValue);
        BigDecimal riskPerMicroContract = stopLossPoints.multiply(microPointValue);

        // Calculate the number of contracts based on ticker size
        BigDecimal numberOfContracts;
        BigDecimal actualRisk;

        if (tickerSize.equals("micro")) {
            numberOfContracts = riskBudget.divide(riskPerMicroContract, 0, RoundingMode.DOWN);
            actualRisk = numberOfContracts.multiply(riskPerMicroContract);
        } else if (tickerSize.equals("standard")) {
            numberOfContracts = riskBudget.divide(riskPerStandardContract, 0, RoundingMode.DOWN);
            actualRisk = numberOfContracts.multiply(riskPerStandardContract);
        } else {
            System.out.println("Enter Standard or Micro.");
            return;
        }

        // Check whether the trader can afford at least one contract
        if (numberOfContracts.signum() == 0) {
            System.out.println("Risk budget is insufficient for one contract.");
            return;
        }

        // Split the risk-to-reward ratio into an array
        String[] riskToRewardRatio = riskToRewardRatioInput.split(":", -1);

        // Validate the risk-to-reward ratio format
        if (riskToRewardRatio.length != 2) {
            System.out.println("Enter a ratio such as 1:2.5.");
            return;
        }

        // Convert both risk and reward into BigDecimals
        BigDecimal risk;
        BigDecimal reward;

        try {
            risk = new BigDecimal(riskToRewardRatio[0].trim());
            reward = new BigDecimal(riskToRewardRatio[1].trim());
        } catch (NumberFormatException e) {
            System.out.println("Both sides of the ratio must be numbers.");
            return;
        }

        // Ensure both risk and reward are positive
        if (risk.signum() <= 0 || reward.signum() <= 0) {
            System.out.println("Risk and reward must be greater than zero.");
            return;
        }

        // Calculate potential profit
        BigDecimal potentialProfit = actualRisk.multiply(reward)
                .divide(risk, 2, RoundingMode.HALF_UP);

        // Calculate potential balances after a winning or losing trade
        BigDecimal balanceAfterWin = dayStartingBalance.add(potentialProfit);
        BigDecimal balanceAfterLoss = dayStartingBalance.subtract(actualRisk);

        // Displaying results to the user
        System.out.println("======= TRADING RISK CALCULATOR =======");
        System.out.println();

        System.out.printf("Trader Name: %s%n", name);
        System.out.printf("Starting Account Balance of the Day: %.2f%n", dayStartingBalance);
        System.out.printf("Risk Percentage Per Trade: %.2f%%%n", riskPercentageInput);
        System.out.printf("Risk-to-Reward Ratio: %.2f:%.2f%n", risk, reward);

        System.out.println();
        System.out.printf("Number of Contracts to Use: %.0f%n", numberOfContracts);
        System.out.println();

        System.out.printf("Risk in Ticks: %.0f%n", riskInTicks);
        System.out.printf("Risk in Points: %.2f%n", stopLossPoints);
        System.out.printf("Maximum Risk Budget: $%.2f%n", riskBudget);
        System.out.printf("Actual Risk: $%.2f%n", actualRisk);

        System.out.println();
        System.out.printf("Potential Profit: $%.2f%n", potentialProfit);
        System.out.println();

        System.out.printf("Balance if trade won: %.2f%n", balanceAfterWin);
        System.out.printf("Balance if trade lost: %.2f%n", balanceAfterLoss);

        System.out.println();
        System.out.print("=======================================");

        sc.close();
    }
}