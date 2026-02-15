/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BankSystem;

/**
 *
 * @author bekoa
 */
public class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public synchronized void deposit (int amount){
        if(amount>=1){
            balance+=amount;
            System.out.println("you deposit amount = "+amount);
            System.out.println("and your balance now is = "+ balance);
            notify();
        }
        else{
            System.out.println("the amount can't be in negative");
        }
        
    }
    void withdraw(int amount){
        if (amount<balance) {
            balance-=amount;
            System.out.println("you withdraw this amount = "+amount);
            System.out.println("transaction done succesfully and your balance now = "+balance);
        }
        else if(amount<100){
            System.out.println("can't withdraw this amount");
        }
        else{
            System.out.println("there is not enough money");
            try {
                wait();   // Wait until deposit happens
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}
