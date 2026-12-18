package basics;
/*
Independent Exercise #2 — Bank Deposit Calculator
Open IntelliJ and create a new Java class inside your basics package.

Class name: BankDepositCalculator
Requirements
Create a program that reads the following information from the user in order.
1. Account number
2. Account holder's full name
3. Current account balance
4. Deposit amount
Calculate the new balance after the deposit.
Sample input
12345678
Ash Algabsani
2500.75
500.50

Expected output
===== DEPOSIT RECEIPT =====

Account Holder: Ash Algabsani
Account Number: 12345678
Previous Balance: $2500.75
Deposit Amount: $500.50
New Balance: $3001.25

===========================

Rules
- Use Scanner for all four inputs.
- Choose appropriate data types yourself.
- Use meaningful camelCase variable names.
- Use printf() for monetary values with two decimal places.
- Include the empty lines.
- No hardcoding input values.
- No loops or conditional statements required.
- Try writing the entire program from memory.
Things to watch out for
- Scanner's leftover newline behavior.
- Reading a full name containing spaces.
- Formatting monetary values.
Exercise created by: ChatGPT
Solution written & solved by: Ash Algabsani
 */

import java.math.BigDecimal;
import java.util.Scanner;

public class BankDepositCalculator {
    public static void main(String[] args) {

        // Read account information
        Scanner sc = new Scanner(System.in);
        String accountNumber = sc.nextLine();
        String accountHolder = sc.nextLine();
        BigDecimal currentBalance = sc.nextBigDecimal();
        BigDecimal depositAmount = sc.nextBigDecimal();

        // Calculate new balance
        BigDecimal newBalance = currentBalance.add(depositAmount);

        // Print deposit receipt

        System.out.println("===== DEPOSIT RECEIPT =====");
        System.out.println();
        System.out.printf("Account Holder: %s%n", accountHolder);
        System.out.printf("Account Number: %s%n", accountNumber);
        System.out.printf("Previous Balance: $%.2f%n", currentBalance);
        System.out.printf("Deposit Amount: $%.2f%n", depositAmount);
        System.out.printf("New Balance: $%.2f%n", newBalance);
        System.out.println();
        System.out.println("===========================");

        sc.close();
    }
}





























