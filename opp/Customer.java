package customer;

import bank.Account;

public class Customer extends Account {

    public void display() {
        // System.out.println(accountType); // Not accessible
        System.out.println("Account Number: " + accountNumber);
    }
}