import java.util.Scanner;

class BankAccount {
    double deposit;
    double rate;   // Interest rate in percentage
    int time;      // Time in years

    // Constructor
    BankAccount(double deposit, double rate, int time) {
        this.deposit = deposit;
        this.rate = rate;
        this.time = time;
    }

    // Method to calculate and display interest
    void calculateInterest() {
        // Simple Interest = (P × R × T) / 100
        double simpleInterest = (deposit * rate * time) / 100;

        // Compound Interest = P × ( (1 + R/100)^T - 1 )
        double compoundInterest = deposit * (Math.pow((1 + rate / 100), time) - 1);

        // Updated amount after interest
        double updatedAmountSI = deposit + simpleInterest;
        double updatedAmountCI = deposit + compoundInterest;

        // Display results
        System.out.println("\n--- Interest Calculation ---");
        System.out.println("Initial Deposit: " + deposit);
        System.out.println("Simple Interest: " + simpleInterest);
        System.out.println("Amount after Simple Interest: " + updatedAmountSI);
        System.out.println("Compound Interest: " + compoundInterest);
        System.out.println("Amount after Compound Interest: " + updatedAmountCI);
    }
}

public class BankInterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter deposit amount: ");
        double deposit = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter time period in years: ");
        int time = sc.nextInt();

        // Creating object and calculating interest
        BankAccount account = new BankAccount(deposit, rate, time);
        account.calculateInterest();

        sc.close();
    }
}