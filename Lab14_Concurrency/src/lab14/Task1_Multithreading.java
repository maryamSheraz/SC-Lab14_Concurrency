package lab14;

// Thread using Thread class
class NumberThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
        }
    }
}

// Thread using Runnable interface
class SquareRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square: " + (i * i));
        }
    }
}

public class Task1_Multithreading {
    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        Thread t2 = new Thread(new SquareRunnable());

        t1.start();
        t2.start();
    }
}
