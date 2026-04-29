import java.util.Scanner;

public class Test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stock stock = new Stock();
        int choix;

        do {
            System.out.println("===== MENU =====");
            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Augmenter quantité");
            System.out.println("2 : Modifier");
            System.out.println("3 : Supprimer");
            System.out.println("4 : Consulter");
            System.out.println("5 : Quitter");
            choix = sc.nextInt();

            switch (choix) {

                case 0:
                    System.out.println("Choisir la catégorie :");
                    System.out.println("0 : OrdinateurDeBureau");
                    System.out.println("1 : OrdinateurPortable");
                    System.out.println("2 : Mobile");
                    System.out.println("3 : Stockage");
                    System.out.println("4 : Peripheriques");
                    int type = sc.nextInt();
                    break;

                case 4:
                    stock.afficher();
                    break;
            }
        } while (choix != 5);
    }
}
