package org.example.logic;

import org.example.entity.MovieTheater;

import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public class Client implements Runnable {

    private final int id;
    private static final ReentrantLock lock = new ReentrantLock(true);

    private static final List<String> names = List.of(
            "Alejo", "Jorge", "Santiago", "Nestor", "Max", "Toby", "Luz", "Luis", "Paula"
    );

    private static final Random random = new Random();

    public final String name;

    public Client(int id) {
        this.id = id;
        this.name = names.get(random.nextInt(names.size()));
    }

    @Override
    public void run() {
        try {
            lock.lock();
            if (MovieTheater.buySeat()) {
                System.out.println("Asiento de " + name + " registrado con éxito.");
                MovieTheater.addList(id);
                Thread.sleep(1000);
            } else {
                System.out.println(name + ", no hay asientos disponibles, ven otro día.");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException("No fue posible registrar el asiento de " + name);
        } finally {
            lock.unlock();
        }
    }
}
