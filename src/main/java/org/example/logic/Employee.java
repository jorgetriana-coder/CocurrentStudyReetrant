package org.example.logic;

import org.example.entity.MovieTheater;

import java.util.concurrent.locks.ReentrantLock;

public class Employee implements Runnable {

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
        if (lock.tryLock()) {
            String name = "Cine Colombia";
            try {
                if (MovieTheater.enableSeat()) {
                    System.out.println(name + " ha agregado 5 asientos.");
                    Thread.sleep(6000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException("ocurrio un problema");
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println("Hilo ocupado, ejecucion rechazada");
        }
    }
}
