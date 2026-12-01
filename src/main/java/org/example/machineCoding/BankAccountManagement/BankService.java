package org.example.machineCoding.BankAccountManagement;

import java.util.HashMap;
import java.util.Map;

public class BankService {

    Map<Integer, BankAccount> map;

    public BankService(){
        map = new HashMap<>();
    }

    public void createAccount(int accountNumber, String holderName, double initialBalance){
        if(map.containsKey(accountNumber)){
            System.out.println("Account already exist, can't create new account with same ac");
            return;
        }

        if(initialBalance < 0){
            System.out.println("Initial balance can't be negative");
            return;
        }

        BankAccount account = new BankAccount(accountNumber, holderName, initialBalance);
        map.put(accountNumber, account);
    }

    public void deposit(int accountNumber, double amount){
        if(!map.containsKey(accountNumber)){
            System.out.println("Account doesn't exist");
            return;
        }
        BankAccount bankAccount = map.get(accountNumber);

        bankAccount.deposit(amount);
    }

    public void withdraw(int accountNumber, double amount){
        if(!map.containsKey(accountNumber)){
            System.out.println("Account doesn't exist");
            return;
        }

        BankAccount account = map.get(accountNumber);
        account.withdraw(amount);
    }

    public double checkBalance(int accountNumber){
        if(!map.containsKey(accountNumber)){
            System.out.println("Account doesn't exist");
            return 0.0;
        }
        BankAccount bankAccount = map.get(accountNumber);
        return bankAccount.getBalance();
    }

    public void transfer(int fromAccount, int toAccount, double amount){
        if(!map.containsKey(fromAccount)){
            System.out.println("from account doesn't exist");
            return;
        }

        if(!map.containsKey(toAccount)){
            System.out.println("To account doesn't exist");
            return;
        }

        if(toAccount == fromAccount){
            System.out.println("Can't transfer in same account");
        }

        BankAccount fromBankAccount = map.get(fromAccount);
        BankAccount toBankAccount = map.get(toAccount);
        fromBankAccount.withdraw(amount);
        toBankAccount.deposit(amount);
    }
}
