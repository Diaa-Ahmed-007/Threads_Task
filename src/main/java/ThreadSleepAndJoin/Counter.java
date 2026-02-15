/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThreadSleepAndJoin;

/**
 *
 * @author bekoa
 */
public class Counter implements Runnable {
    private int couter = 0;

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            couter++;
        }
    }

    public int getCouter() {
        return couter;
    }
    
}
