/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BankSystem;

/**
 *
 * @author bekoa
 */
public class BankSystemMain {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);

        Depositor depositor = new Depositor(account);
        Withdrawer withdrawer = new Withdrawer(account);

        depositor.start();
        withdrawer.start();
    }
}
