public class Peripheriques extends Article {

    private String technologieDeConnexion;
    private String interfaceAvecOrdinateur;

    public Peripheriques(int id, String nom, String reference, double prix,
                        String technologieDeConnexion, String interfaceAvecOrdinateur) {
        super(id, nom, reference, prix);
        this.technologieDeConnexion = technologieDeConnexion;
        this.interfaceAvecOrdinateur = interfaceAvecOrdinateur;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Connexion: " + technologieDeConnexion
                + ", Interface: " + interfaceAvecOrdinateur;
    }
}
