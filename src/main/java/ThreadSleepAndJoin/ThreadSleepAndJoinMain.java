/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ThreadSleepAndJoin;

/**
 *
 * @author bekoa
 */
public class ThreadSleepAndJoinMain {
    public static void main(String[] args) throws InterruptedException {
        //Print numbers 1 to 5 with a 1-second delay between each number using sleep()
        for (int i = 1; i < 6; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("--------------------------------------------");
        //Create two threads. Make the main thread wait for them to finish using join()
        Counter c = new Counter();
        Thread t1 = new Thread(c);
        Thread t2 = new Thread(c);
        t1.start();
        t2.start();
        
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException  e) {
            e.printStackTrace();
        }
        System.out.println(c.getCouter());
    }
}
