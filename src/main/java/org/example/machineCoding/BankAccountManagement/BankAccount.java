package org.example.machineCoding.BankAccountManagement;

public class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;
    public BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber(){
        return this.accountNumber;
    }

    public double getBalance(){
        return this.balance;
    }

    public void deposit(double amount){
        if(amount < 0){
            System.out.println("Amount can't be negative");
            return;
        }
        this.balance += amount;
    }

    public void withdraw(double amount){
        if(amount < 0){
            System.out.println("Amount can't be negative");
            return;
        }
        if(this.balance < amount){
            System.out.println("Insufficient fund");
            return;
        }

        this.balance -= amount;
    }
}
