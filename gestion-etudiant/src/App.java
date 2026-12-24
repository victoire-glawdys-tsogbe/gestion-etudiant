import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Une liste vide qui ne peut contenir que des Etudiant
        ArrayList<Etudiant> etudiants = new ArrayList<>();

        // On ajoute des étudiants dans la liste
        /*
         * int prochainId = 4;
         * etudiants.add(new Etudiant(1, "Dupont", "Marie", 20));
         * etudiants.add(new Etudiant(2, "Daniel", "Eleebin", 23));
         * etudiants.add(new Etudiant(3, "Glawdys", "Victoire", 30));
         */

        // ici, prochainId vaut automatiquement 4 donc si je venais a ajouter un autre
        // étudiant dans le code
        // pas besoin de changer prochainId qui est = 4 en = 5....
        int prochainId = 1;
        etudiants.add(new Etudiant(prochainId++, "Dupont", "Marie", 20));
        etudiants.add(new Etudiant(prochainId++, "Daniel", "Eleebin", 23));
        etudiants.add(new Etudiant(prochainId++, "Glawdys", "Victoire", 30));

        // On affiche combien il y en a
        System.out.println("Nombre d'étudiants : " + etudiants.size());

        Scanner scanner = new Scanner(System.in);
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Afficher les étudiants");
            System.out.println("2. Ajouter un étudiant");
            System.out.println("3. Rechercher un étudiant par nom");
            System.out.println("4. Supprimer un étudiant");
            System.out.println("5. Modifier un étudiant");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            if (choix == 1) {
                for (Etudiant e : etudiants) {
                    System.out.println(e);
                }
            } else if (choix == 2) {
                System.out.print("Nom : ");
                String nom = scanner.next();
                System.out.print("Prénom : ");
                String prenom = scanner.next();
                System.out.print("Âge : ");
                int age = scanner.nextInt();
                etudiants.add(new Etudiant(prochainId++, nom, prenom, age));
                // etudiants.add(new Etudiant(id, nom, prenom, age));
                // int id = prochainId; prochainId++;
                System.out.println("Étudiant ajouté !");
            } else if (choix == 3) {
                System.out.print("Nom à rechercher : ");
                String nomRecherche = scanner.next();
                boolean trouve = false;
                for (Etudiant e : etudiants) {
                    if (e.getNom().equalsIgnoreCase(nomRecherche)) {
                        System.out.println(e);
                        trouve = true;
                    }
                }
                if (!trouve) {
                    System.out.println("Aucun étudiant ne s'appelle " + nomRecherche + ".");
                }
            } else if (choix == 4) {
                System.out.print("Id de l'étudiant à supprimer : ");
                int idASupprimer = scanner.nextInt();
                Etudiant aSupprimer = null;
                for (Etudiant e : etudiants) {
                    if (e.getId() == idASupprimer) {
                        aSupprimer = e;
                    }
                }
                if (aSupprimer != null) {
                    etudiants.remove(aSupprimer);
                    System.out.println("Étudiant supprimé : " + aSupprimer);
                } else {
                    System.out.println("Aucun étudiant avec l'id " + idASupprimer + ".");
                }
            } else if (choix == 5) {
                System.out.print("Id de l'étudiant à modifier : ");
                int idAModifier = scanner.nextInt();
                Etudiant aModifier = null;
                for (Etudiant e : etudiants) {
                    if (e.getId() == idAModifier) {
                        aModifier = e;
                    }
                }
                if (aModifier != null) {
                    System.out.print("Nom:");
                    String nom = scanner.next();
                    System.out.print("Prenom:");
                    String prenom = scanner.next();
                    System.out.print("Âge:");
                    int age = scanner.nextInt();
                    aModifier.setNom(nom);
                    aModifier.setPrenom(prenom);
                    aModifier.setAge(age);
                    System.out.println("Étudiant modifié : " + aModifier);

                } else {
                    System.out.println("Aucun étudiant avec l'id " + idAModifier + ".");
                }
            }
        }
        System.out.println("Au revoir !");
        scanner.close();
    }
}
