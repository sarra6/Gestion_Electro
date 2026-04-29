public abstract class Ordinateur extends AppareilInformatique {

    private long disqueDur;
    private String carteGraphique;

    public Ordinateur(int id, String nom, String reference, double prix,
                    double resolutionEcran, String processeur, long ram,
                    SystemeExploitation systeme, long disqueDur, String carteGraphique) {

        super(id, nom, reference, prix, resolutionEcran, processeur, ram, systeme);
        this.disqueDur = disqueDur;
        this.carteGraphique = carteGraphique;
    }

    public long getDisqueDur() { return disqueDur; }
    public String getCarteGraphique() { return carteGraphique; }

    public void setDisqueDur(long disqueDur) { this.disqueDur = disqueDur; }
    public void setCarteGraphique(String carteGraphique) { this.carteGraphique = carteGraphique; }

    @Override
    public String toString() {
        return super.toString() + ", HDD: " + disqueDur + ", GPU: " + carteGraphique;
    }
}
