 package os2_tp1;
class Athlete extends Thread {

    String name;
    int time;

    static int position = 0;
    static String[] ranking = new String[3];

    Athlete(String name, int time) {
        this.name = name;
        this.time = time;
    }

    public void run() {

        for (int lap = 1; lap <= 15; lap++) {

            try {
                Thread.sleep(time);//what is this try and thread sleep
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }

            System.out.println(name + " is at lap: " + lap);
        }

        System.out.println(name + " finally, I arrived");

        synchronized (Athlete.class) {
            position++;
            ranking[position - 1] = name;
        }//what is syncronyzed
    }
}


public class Main {

    public static void main(String[] args) {

        Athlete ali = new Athlete("Ali", 500);
        Athlete bilel = new Athlete("Bilel", 700);
        Athlete toufik = new Athlete("Toufik", 900);

        ali.start();
        bilel.start();
        toufik.start();

        try {
            ali.join();
            bilel.join();
            toufik.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        System.out.println("Competition is over!");

        System.out.println("Final Ranking:");

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + " : " + Athlete.ranking[i]);
        }
    }
}//join

