package com.pluralsight;

public class ForLoop {
    // add the throws InterruptedException to update the main method
    public static void main(String[] args)throws InterruptedException {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
            Thread.sleep(1000); // you have to add this so it can give it a pause for the countdown.
        }
        System.out.println("Launch!"); // print this after so it will print after the countdown
    }

}
