class MyThread implements Runnable {
    String msg;

    MyThread(String m) {
        msg = m;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(msg + " - " + i);
            try {
                Thread.sleep(1000); // Pauses execution for 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class RunThread {
    public static void main(String[] args) {
        // Creating Runnable objects
        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");

        // Creating actual threads
        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);

        // Starting the threads
        thread1.start();
        thread2.start();
    }
}
