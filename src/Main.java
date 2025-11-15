import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Liste des documents (Livre, Magazine, Journal, Disque)
        ArrayList<Document> documents = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("=== MENU BIBLIOTHEQUE ===");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher tous les documents");
            System.out.println("3. Supprimer un document");
            System.out.println("4. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine(); // nettoyer entrée

            switch (choix) {

                case 1:
                    // ----- CREATE -----
                    Livre l = new Livre();

                    System.out.print("Code : ");
                    l.setCode(sc.nextLine());

                    System.out.print("Titre : ");
                    l.setTitre(sc.nextLine());

                    System.out.print("Auteur : ");
                    l.setAuteur(sc.nextLine());

                    System.out.print("Année publication : ");
                    l.setAnneePublication(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Disponibilité (true/false) : ");
                    l.setDisponibilite(sc.nextBoolean());
                    sc.nextLine();

                    System.out.print("Nombre d'exemplaires : ");
                    l.setNombreExemplaires(sc.nextInt());
                    sc.nextLine();

                    // attributs spécifiques Livre
                    System.out.print("Nombre de pages : ");
                    l.setNombrePages(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Genre : ");
                    l.setGenre(sc.nextLine());

                    System.out.print("Langue : ");
                    l.setLangue(sc.nextLine());

                    System.out.print("ISBN : ");
                    l.setIsbn(sc.nextLine());

                    System.out.print("Résumé : ");
                    l.setResume(sc.nextLine());

                    documents.add(l);
                    System.out.println("Livre ajouté !");
                    break;

                case 2:
                    // ----- READ -----
                    System.out.println("=== LISTE DES DOCUMENTS ===");
                    for (Document d : documents) {
                        System.out.println(d.getCode() + " - " + d.getTitre() + " (" + d.getAuteur() + ")");
                    }
                    break;

                case 3:
                    // ----- DELETE -----
                    System.out.print("Entrez le code du document à supprimer : ");
                    String codeSuppr = sc.nextLine();

                    Document aSupprimer = null;
                    for (Document d : documents) {
                        if (d.getCode().equals(codeSuppr)) {
                            aSupprimer = d;
                            break;
                        }
                    }

                    if (aSupprimer != null) {
                        documents.remove(aSupprimer);
                        System.out.println("Document supprimé !");
                    } else {
                        System.out.println("Document introuvable.");
                    }
                    break;

                case 4:
                    System.out.println("Fermeture du programme...");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 4);

        sc.close();
    }
}
