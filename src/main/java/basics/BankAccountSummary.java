package basics;
/*
🎯 Independent Exercise #1 — Bank Account Summary
Let's put your knowledge into practice.

Location: java-fundamentals/src/main/java/basics/

Class name: BankAccountSummary
Requirements
Declare variables representing:
- Account holder's name
- Account number
- Account balance
- Whether the account is active
Choose the appropriate data types yourself.
Expected output
===== BANK ACCOUNT SUMMARY =====

Account Holder: Ash
Account Number: 12345678
Account Balance: $2500.75
Active: true

================================

Rules
- Use variables for all four values.
- Use string concatenation.
- Include the empty lines.
- No Scanner required.
- No hardcoding the four values inside print statements.
- Try writing the entire program from memory.

Exercise created by: ChatGPT
Solution written by: Ash Algabsani
 */

public class BankAccountSummary {
    public static void main(String[] args) {
        String accountHolder = "Ash";
        int accountNumber = 12345678;
        double accountBalance = 2500.75;
        boolean isActive = true;

        System.out.println("===== BANK ACCOUNT SUMMARY =====");
        System.out.println();
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: $" + accountBalance);
        System.out.println("Active: " + isActive);
        System.out.println();
        System.out.println("================================");
    }
};