package com.company.Test.threads.executors;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Test {
    public static void main(String[] args) {
                TaskManager taskManager = new TaskManager();

                // Створюємо список завдань
                List<Callable<Integer>> tasks = new ArrayList<>();
                for (int i = 0; i < 5; i++) {
                    tasks.add(new Task());
                }

                // Надсилаємо завдання для виконання
                List<Future<Integer>> results = taskManager.submitTasks(tasks);

                // Плануємо періодичне завдання для перевірки стану
                taskManager.schedulePeriodicTask(() -> {
                    System.out.println("Checking state...");
                    for (Future<Integer> result : results) {
                        if (result.isDone()) {
                            try {
                                System.out.println("Tasks result: " + result.get());
                            } catch (InterruptedException | ExecutionException e) {
                                e.printStackTrace();
                            }
                        } else {
                            System.out.println("Task is loading...");
                        }
                    }
                }, 2, 5); // Початкова затримка 2 секунди, інтервал 5 секунд

                // Плануємо завдання з затримкою
                taskManager.scheduleDelayedTask(() -> {
                    System.out.println("Adding new tasks...");
                    List<Callable<Integer>> newTasks = new ArrayList<>();
                    for (int i = 0; i < 3; i++) {
                        newTasks.add(new Task());
                    }
                    taskManager.submitTasks(newTasks);
                }, 12); // Затримка 10 секунд

                // Даємо час для виконання запланованих завдань
                try {
                    Thread.sleep(20000); // Чекаємо 20 секунд перед завершенням
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Завершення роботи всіх служб
                taskManager.shutdown();
            }
        }



