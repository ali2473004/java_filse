package genie_logisiel_tp1ex4;

class BoiteEmb {

    private int taille;
    private boolean ouverte;
    private BoiteEmb contenu;
    private BoiteEmb conteneur;

    public BoiteEmb(int taille) {
        this.taille = taille;
        this.ouverte = false;
        this.contenu = null;
        this.conteneur = null;
    }

    public void ouvrir() {
        if (!ouverte && conteneur == null) {
            ouverte = true;
            System.out.println("Boite ouverte.");
        } else {
            System.out.println("Impossible d'ouvrir la boite.");
        }
    }

    public void fermer() {
        if (ouverte && conteneur == null) {
            ouverte = false;
            System.out.println("Boite fermee.");
        } else {
            System.out.println("Impossible de fermer la boite.");
        }
    }

    public void placerDans(BoiteEmb b) {
        if (b != null &&
            b != this &&
            !ouverte &&
            conteneur == null &&
            b.ouverte &&
            b.contenu == null &&
            b.taille > taille) {

            conteneur = b;
            b.contenu = this;
            System.out.println("Boite placee avec succes.");
        } else {
            System.out.println("Impossible de placer la boite.");
        }
    }

    public void sortirDe(BoiteEmb b) {
        if (b != null && conteneur == b && b.ouverte) {
            b.contenu = null;
            conteneur = null;
            System.out.println("Boite retiree avec succes.");
        } else {
            System.out.println("Impossible de retirer la boite.");
        }
    }

    public static void main(String[] args) {

        BoiteEmb petite = new BoiteEmb(2);
        BoiteEmb grande = new BoiteEmb(5);

        grande.ouvrir();

        petite.placerDans(grande);

        petite.sortirDe(grande);

        grande.fermer();

        petite.ouvrir();

        petite.fermer();
    }
}