package com.company.Test.threads.restaurantSemaphore;

public class Client implements Runnable{
    private String name;
    private Restaurant restaurant;

    public Client(String name, Restaurant restaurant) {
        this.name = name;
        this.restaurant = restaurant;
    }

    @Override
    public void run() {
enteringIntoRestaurant();
doOrder();
eating();
    }

    private void doOrder() {
            System.out.println(this.getName() + " is doing the order");
            System.out.println(this.getName() + " is waiting for his order");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
        }
    }

    private void enteringIntoRestaurant() {
        try {
            restaurant.getSemaphore().acquire();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void eating() {
        System.out.println(this.getName() + " is eating his order");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(this.getName() + " leave the restaurant");
        restaurant.getSemaphore().release();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
