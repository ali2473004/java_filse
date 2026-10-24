package wii;

public class MyFirstThreadRun implements Runnable {
    private int id;

    public MyFirstThreadRun(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 20; i++) {
            System.out.println("MyFirstThreadRun, i = " + i);
        }
    }

    public static void main(String[] args) {
        MyFirstThread T1 = new MyFirstThread(0);
        MyFirstThreadRun TR = new MyFirstThreadRun(0);
        Thread T2 = new Thread(TR);

        T1.start();
        T2.start();
    }
}
