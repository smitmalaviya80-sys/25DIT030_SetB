package app;

import model.*;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter( new String[]{"Pizza", "Soup", "Sushi", "Pasta"},sales),

            new OnlineCounter(new String[]{"Soup", "Pasta", "Burger", "Pizza"},sales)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(counters[i],counters[i].getName());

            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        System.out.println(" Day summary");

        for (Counter c : counters) {
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), " + c.getRejected() + " rejected, Rs. " + c.getAmount());
        }

        System.out.println("Total bills: " + sales.getBillCount());

        System.out.println("Rejected: " + (counters[0].getRejected() + counters[1].getRejected()));
        

        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}