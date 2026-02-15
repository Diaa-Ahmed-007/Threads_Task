/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BankSystem;

/**
 *
 * @author bekoa
 */
public class Depositor extends Thread{
    
    private BankAccount account;

    public Depositor(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {

            account.deposit(100);

            try {
                Thread.sleep(2000);  // 2 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
