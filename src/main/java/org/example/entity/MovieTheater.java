package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class MovieTheater {

    private static int seats = 0;
    public static final List<Integer> history = new ArrayList<>();
    public static boolean execute = true;

    public static boolean buySeat() {
        if (seats > 0) {
            seats--;
            System.out.println("Asientos disponibles: " + seats);
            return true;
        } else {
            return false;
        }
    }

    public static boolean enableSeat() {
        seats = seats + 5;
        System.out.println("Total de asientos: " + seats);
        return true;
    }

    public static void addList(int id) {
        history.add(id);
        System.out.println(history);
    }

    public static void clearList() {
        try {
            Thread.sleep(10000);
            history.clear();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void stop() {
        try {
            Thread.sleep(30000);
            execute = false;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
