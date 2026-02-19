package org.example;

import org.example.exception.BusinessException;
import org.example.logic.CleanerList;
import org.example.logic.Client;
import org.example.logic.Employee;
import org.example.logic.StopService;

import java.util.Random;

import static org.example.entity.MovieTheater.execute;

public class Main {
    static void main() throws InterruptedException, BusinessException {

        //todo: recrear todo esto con synchronize y volatile

        Random random = new Random();
        int min = 1000000000;
        int max = 1999999999;

        Thread principalThread = new Thread(new StopService());
        principalThread.start();

        while (execute) {
            Thread threadCleanerList = new Thread(new CleanerList());
            threadCleanerList.start();
            int id = random.nextInt(max - min + 1) + min;
            Thread threadClient = new Thread(new Client(id));
            threadClient.start();
            Thread threadEmployee = new Thread(new Employee());
            threadEmployee.setDaemon(true);
            threadEmployee.start();
            Thread.sleep(1000);
        }
        principalThread.interrupt();
        throw new BusinessException("Inició la función, no se permite el ingreso");
    }
}
