public class Mobile extends AppareilInformatique {

    private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(int id, String nom, String reference, double prix,
                double resolutionEcran, String processeur, long ram,
                SystemeExploitation systeme, 
                double appareilPhotoArriere, double appareilPhotoFrontal,
                int nbSim, long capaciteBatterie) {

        super(id, nom, reference, prix, resolutionEcran, processeur, ram, systeme);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }

    @Override
    public int garantirAppareil() {
        return (getPrix() > 1000) ? 2 : 1;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Caméra arrière: " + appareilPhotoArriere
                + ", Caméra frontale: " + appareilPhotoFrontal
                + ", SIM: " + nbSim
                + ", Batterie: " + capaciteBatterie
                + ", Garantie: " + garantirAppareil() + " ans";
    }
}
