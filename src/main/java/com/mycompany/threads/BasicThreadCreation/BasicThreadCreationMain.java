/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threads.BasicThreadCreation;

/**
 *
 * @author bekoa
 */
public class BasicThreadCreationMain {
    public static void main(String[] args) {
        //Create a class that extends Thread, override run() method, and print "Hello from thread". Start the thread.
        School school = new School();
        school.start();
        System.out.println("------------------------------------------");
        //Create a class that implements Runnable and prints the current thread name and a message.
        Student student = new Student();
        Thread t1 = new Thread(student);
        t1.start();
    }
}
