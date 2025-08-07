import java.util.Scanner;

class ThreadA extends Thread {
    int a;

    public ThreadA(int b) {
        a = b;
    }

    public void run() {
        for (int i = a; i < a + 10; i++) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            System.out.println(i);
        }
    }
}

class Multithread {
    public static void main(String[] args) {
        int l, m;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter two starting numbers: ");
        l = s.nextInt();
        m = s.nextInt();
        ThreadA t1 = new ThreadA(l);
        ThreadA t2 = new ThreadA(m);
        t1.start();
        t2.start();
    }
}
