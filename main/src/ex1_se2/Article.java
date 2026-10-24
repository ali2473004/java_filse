package ex1_se2;
//finel_use+seter and geters
public class Article {
    private String ref;
    private String des;
    private double prixHT;
    final double tva = 0.2;

    public Article() {
    }

    public Article(String ref, String des, double prixHT) {
        this.ref = ref;
        this.des = des;
        this.prixHT = prixHT;
    }

    public Article(String ref, String des) {
        this.ref = ref;
        this.des = des;
    }

    public double CalculatePriceTTc() {
        return prixHT + (prixHT * tva);
    }

    public boolean IsExpensive() {
        return prixHT > 10000;
    }

    @Override
    public String toString() {
        return "Article [ref=" + ref + ", des=" + des + ", prixHT=" + prixHT + 
               ", TTC price=" + CalculatePriceTTc() + "]";
    }
}
