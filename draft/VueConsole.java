package vue;

import modele.CritereRecherche;
import modele.DomaineSkiable;
import modele.Itineraire;
import modele.Point;

import java.util.Collection;
import java.util.Scanner;

public class VueConsole {
    private final Scanner clavier = new Scanner(System.in);

    // Menus
    public int afficherMenuPrincipal() {
        System.out.println("Bienvenue sur Snow Ride");
        System.out.println("1. Utiliser le domaine");
        System.out.println("2. Gérer le domaine");
        System.out.println("0. Quitter");
        return lireNombre("Votre choix : ");
    }

    public int afficherMenuUsager() {
        System.out.println("Menu utilisateur");
        System.out.println("1. Voir le domaine");
        System.out.println("2. Chercher un trajet");
        System.out.println("0. Retour");
        return lireNombre("Votre choix : ");
    }

    public int afficherMenuGestionnaire() {
        System.out.println("Menu gestionnaire");
        System.out.println("1. Voir le domaine");
        System.out.println("2. Changer l'état d'un élément");
        System.out.println("0. Retour");
        return lireNombre("Votre choix : ");
    }

    // Questions
    public String demanderCheminFichier() {
        System.out.print("Nom du fichier à ouvrir : ");
        return clavier.nextLine();
    }

    public int demanderIdentifiantPoint(String question) {
        return lireNombre(question);
    }

    public int demanderIdentifiantLiaison(String question) {
        return lireNombre(question);
    }

    public boolean demanderNouvelEtat(String nom) {
        System.out.println("Faut-il ouvrir " + nom + " ? (oui/non)");
        return clavier.nextLine().equalsIgnoreCase("oui");
    }

    // Critères laissés pour une prochaine étape
    public CritereRecherche saisirCriteres() {
        return new CritereRecherche();
    }

    public int demanderModeOptimisation() {
        System.out.println("1. Trajet avec moins d'étapes");
        System.out.println("2. Trajet le plus rapide");
        return lireNombre("Votre choix : ");
    }

    // Affichages
    public void afficherDomaine(DomaineSkiable domaine) {
        if (domaine == null) {
            afficherErreur("Aucun domaine n'est chargé.");
            return;
        }

        System.out.println("Domaine : " + domaine.getNom());
        System.out.println("Points du domaine :");
        for (Point point : domaine.getPoints().values()) {
            System.out.println("- " + point.getNom());
        }
    }

    public void afficherItineraire(Itineraire itineraire) {
        if (itineraire == null || itineraire.getLiaisons().isEmpty()) {
            System.out.println("Aucun trajet trouvé.");
            return;
        }

        System.out.println("Trajet trouvé :");
        for (int i = 0; i < itineraire.getLiaisons().size(); i++) {
            System.out.println("- " + itineraire.getLiaisons().get(i).getNom());
        }
    }

    public void afficherPointsInaccessibles(Collection<Point> points, String titre) {
        System.out.println(titre);
        for (Point point : points) {
            System.out.println("- " + point.getNom());
        }
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }

    public void afficherErreur(String message) {
        System.out.println("Erreur : " + message);
    }

    public void fermer() {
        clavier.close();
    }

    private int lireNombre(String question) {
        System.out.print(question);
        return Integer.parseInt(clavier.nextLine());
    }
}
