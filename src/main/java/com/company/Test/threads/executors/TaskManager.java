package com.company.Test.threads.executors;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TaskManager {
    private ExecutorService service;
    private final ScheduledExecutorService scheduledExecutorService;

    public TaskManager() {
        this.scheduledExecutorService = Executors.newScheduledThreadPool(2);
        this.service = Executors.newFixedThreadPool(5);
    }

    List<Future<Integer>> submitTasks(List<Callable<Integer>> tasksList)  {
        List<Future<Integer>> futureList = new ArrayList<>();
        for (Callable<Integer> t:tasksList){
           Future<Integer> future=service.submit(t);
            try {
                System.out.println(future.get());
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }
            futureList.add(future);
        }
        return futureList;
    }


    public void schedulePeriodicTask(Runnable task, int initialDelay, int period) {
        // Плануємо періодичне виконання завдання
        scheduledExecutorService.scheduleAtFixedRate(task, initialDelay, period, TimeUnit.SECONDS);
    }

    public void scheduleDelayedTask(Runnable task, int delay) {
        // Плануємо виконання завдання з затримкою
        scheduledExecutorService.schedule(task, delay, TimeUnit.SECONDS);
    }

    public void shutdown() {
        service.shutdown();
        scheduledExecutorService.shutdown();
    }
}
