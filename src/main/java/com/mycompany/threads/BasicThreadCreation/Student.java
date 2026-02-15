/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threads.BasicThreadCreation;

/**
 *
 * @author bekoa
 */
public class Student implements Runnable{

    @Override
    public void run() {
        System.out.println("current thread name: "+ Thread.currentThread().getName());
        System.out.println("finish thread task");
    }
    
}
