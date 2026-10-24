package wii;

public class MyFirstThread extends Thread {
    private int id;

    public MyFirstThread(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 20; i++) {
            System.out.println("MyFirstThread, i = " + i);
        }
    }
}