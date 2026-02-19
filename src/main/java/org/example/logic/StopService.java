package org.example.logic;

import org.example.entity.MovieTheater;

import java.util.concurrent.locks.ReentrantLock;

public class StopService implements Runnable {

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
        lock.lock();
        MovieTheater.stop();
        lock.unlock();
    }
}
