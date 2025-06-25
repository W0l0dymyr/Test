package com.company.Test.threads.Lock;

import java.util.concurrent.locks.ReentrantLock;

public class Counter {
private int count=0;
private ReentrantLock lock = new ReentrantLock();

public void increment() {
    for (int i=3; i>=0;i--) {
        lock.lock();
        try {
        Thread.sleep(10);
            count = count + 1;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Обробка переривання потоку
        }finally {
            System.out.println("increment"+count);
            lock.unlock();
        }
    }

}



    public void decrement(){
        for (int i=3; i>=0;i--) {
            lock.lock();
            try {
                count--;
            } finally {
                System.out.println("decrement"+count);
                lock.unlock();
            }
        }
    }

    public int getCount() {
        return count;
    }

    //    Створи клас Counter, який містить змінну count і методи для збільшення та зменшення count.
//    Захисти доступ до count за допомогою ReentrantLock так, щоб методи increment і decrement були потокобезпечними.
//    Напиши метод getCount, який повертає значення count.
//    Створи тестовий клас, який створює декілька потоків, що одночасно викликають increment та decrement, і перевіряє коректність роботи Counter.
}
