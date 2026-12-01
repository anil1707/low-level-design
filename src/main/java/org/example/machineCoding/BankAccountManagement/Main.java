package org.example.machineCoding.BankAccountManagement;

public class Main {
    public static void main(String[] args) {
        BankService service = new BankService();

        service.createAccount(101, "Anil", 10000);
        service.createAccount(102, "Rahul", 5000);

// Destination account doesn't exist
        service.transfer(101, 199, 3000);

        System.out.println(service.checkBalance(101)); // 10000
        System.out.println(service.checkBalance(102)); // 5000
    }
}
