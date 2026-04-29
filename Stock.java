import java.util.ArrayList;
public class Stock {
    private ArrayList<Article> articles = new ArrayList<>();

    public void ajouterArticle(Article a) {
        articles.add(a);
    }
    public void ajouterArticle(int id, String nom, String ref, double prix,
                            double res, String cpu, long ram, SystemeExploitation os,
                            long hdd, String gpu, String alim) {
        ajouterArticle(new OrdinateurDeBureau(id, nom, ref, prix, res, cpu, ram, os, hdd, gpu, alim));
    }
    public void ajouterArticlePortable(int id, String nom, String ref, double prix,
                            double res, String cpu, long ram, SystemeExploitation os,
                            long hdd, String gpu, long batterie) {
        ajouterArticle(new OrdinateurPortable(id, nom, ref, prix, res, cpu, ram, os, hdd, gpu, batterie));
    }

    public void ajouterArticleMobile(int id, String nom, String ref, double prix,
                                    double res, String cpu, long ram, SystemeExploitation os,
                                    double camAr, double camFr, int sim, long batt) {
        ajouterArticle(new Mobile(id, nom, ref, prix, res, cpu, ram, os, camAr, camFr, sim, batt));
    }
    public void ajouterArticleStockage(int id, String nom, String ref, double prix, int capacite) {
        ajouterArticle(new ComposantStockage(id, nom, ref, prix, capacite));
    }
    public void ajouterArticlePeripherique(int id, String nom, String ref, double prix,
                                        String tech, String interf) {
        ajouterArticle(new Peripheriques(id, nom, ref, prix, tech, interf));
    }
    public void afficher() {
        for (Article a : articles) {
            System.out.println(a);
        }
    }
}
