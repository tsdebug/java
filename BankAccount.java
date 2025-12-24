// Write a Java program where the "BankAccount" class with members variables accountNumber, balance, totalAccountsCreated and constructor BankAccount and methods deposit, withdraw, getBalance, getAccountNumber and getTotalAccountsCreated().

import java.util.Scanner;
class BankAccount {
    private int accNumber;
    private double balance;
    private static int totalAccountsCreated = 0;
    public BankAccount(int accNumber, double initialBalance) {
        this.accNumber = accNumber;
        this.balance = initialBalance;
        totalAccountsCreated++;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " to Account " + accNumber);
        } else {
            System.out.println("Invalid deposit amount for Account " + accNumber);
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + " from Account " + accNumber);
        } else {
            System.out.println("Insufficient balance or invalid amount for Account " + accNumber);
        }
    }
    public double getBalance() {
        return balance;
    }
    public int getAccountNumber() {
        return accNumber;
    }
    public static int getTotalAccountsCreated() {
        return totalAccountsCreated;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many accounts do you want to create? ");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter Account Number: ");
            int accNum = sc.nextInt();
            System.out.print("Enter Initial Balance: ");
            double bal = sc.nextDouble();
            accounts[i] = new BankAccount(accNum, bal);
        }
        for (BankAccount acc : accounts) {
            System.out.print("\nEnter amount to deposit in Account " + acc.getAccountNumber() + ": ");
            acc.deposit(sc.nextDouble());

            System.out.print("Enter amount to withdraw from Account " + acc.getAccountNumber() + ": ");
            acc.withdraw(sc.nextDouble());
        }
        System.out.println("\n---- Final Balances ----");
        for (BankAccount acc : accounts) {
            System.out.println("Account " + acc.getAccountNumber() + ": " + acc.getBalance());
        }
        System.out.println("Total Accounts Created: " + BankAccount.getTotalAccountsCreated());
        sc.close();
    }
}