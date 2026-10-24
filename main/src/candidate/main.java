package candidate;

public class main {
    public static void main(String[] args) {
        Candidate p1 = new Candidate("saidi", "ali", 'M', 20);
        System.out.println(p1);
        Candidate p2 = new Candidate("amin", "maram", 'f', 20);
        System.out.println(p2);
        if (p1.memlist(p2)) {
            System.out.println("They belong to the same list");
        } else {
            System.out.println("They are in different lists");
        }
    }
}