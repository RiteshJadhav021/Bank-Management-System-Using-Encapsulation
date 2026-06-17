package bank;

import java.util.Scanner;

public class Bank {
    private String name;
    private long accountNo;
    private int pin;
    private long balance;

    public Bank(String name, long accountNo, int pin, int balance) {
        this.name = name;
        this.accountNo = accountNo;
        this.pin = pin;
        this.balance = balance;
    }

    Scanner sc = new Scanner(System.in);

    public void withdraw() {
        System.out.println("Enter the pin ....");

        int newPin = sc.nextInt();

        if (pin == newPin) {
            System.out.println("Enter the amount to withdraw..");
            long amount = sc.nextLong();
            if (amount < balance && amount > 0) {
                balance = (balance - amount);
                System.out.println("amount withdraw successfully...");
                System.out.println("available balance is " + balance);
            } else {
                System.out.println("Insufficient balance....");
            }
        } else {
            System.out.println("please enter correct pin..");
        }
    }

    public String getName() {
        return name;
    }

    public long getAccountNo() {
        return accountNo;
    }

    public long getBalance() {

            return balance;
        }


    public int getPin() {
        return pin;
    }

    public void deposit() {
        System.out.println("Enter the pin..");
        int newPin = sc.nextInt();
        if (pin == newPin) {
            System.out.println("enter the amount to deposit..");
            long amount = sc.nextLong();
            if (amount > 0) {
                balance += amount;
                System.out.println("amount credited successfully...");
                System.out.println("available balance is " + balance);
            } else {
                System.out.println("enter valid amount..");
            }
        }
        else

            System.out.println("please enter correct pin...");
    }
}
