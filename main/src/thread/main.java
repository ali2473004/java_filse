package thread;
class MyThread extends Thread {

    public void run() {
        System.out.println("Hello from thread!");
    }}
public class main {
    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.start();

        System.out.println("Hello from main!");
    }
}