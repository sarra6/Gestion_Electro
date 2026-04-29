public abstract class AppareilInformatique extends Article implements Garantissable {

    private double resolutionEcran;
    private String processeur;
    private long ram;
    private SystemeExploitation systeme;

    public AppareilInformatique(int id, String nom, String reference, double prix,
                                double resolutionEcran, String processeur, long ram,
                                SystemeExploitation systeme) {
        super(id, nom, reference, prix);
        this.resolutionEcran = resolutionEcran;
        this.processeur = processeur;
        this.ram = ram;
        this.systeme = systeme;
    }

    public double getResolutionEcran() { return resolutionEcran; }
    public String getProcesseur() { return processeur; }
    public long getRam() { return ram; }
    public SystemeExploitation getSysteme() { return systeme; }

    public void setResolutionEcran(double resolutionEcran) { this.resolutionEcran = resolutionEcran; }
    public void setProcesseur(String processeur) { this.processeur = processeur; }
    public void setRam(long ram) { this.ram = ram; }
    public void setSysteme(SystemeExploitation systeme) { this.systeme = systeme; }

    @Override
    public abstract int garantirAppareil(); // demandé dans le TP

    @Override
    public String toString() {
        return super.toString()
                + ", Résolution: " + resolutionEcran
                + ", CPU: " + processeur
                + ", RAM: " + ram
                + ", OS: " + systeme;
    }
}
