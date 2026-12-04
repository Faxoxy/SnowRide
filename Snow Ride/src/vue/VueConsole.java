package vue;

import modele.DomaineSkiable;
import modele.Itineraire;
import java.util.Scanner;

/** Affichage et interactions console (couche Vue du MVC). */
public class VueConsole {
    private final Scanner scanner = new Scanner(System.in);

    public int afficherMenuPrincipal() { throw new UnsupportedOperationException("À compléter"); }
    public String demanderCheminFichier() { throw new UnsupportedOperationException("À compléter"); }
    public int demanderIdentifiantPoint(String invite) { throw new UnsupportedOperationException("À compléter"); }
    public void afficherDomaine(DomaineSkiable domaine) { throw new UnsupportedOperationException("À compléter"); }
    public void afficherItineraire(Itineraire itineraire) { throw new UnsupportedOperationException("À compléter"); }
    public void afficherMessage(String message) { throw new UnsupportedOperationException("À compléter"); }
    public void afficherErreur(String message) { throw new UnsupportedOperationException("À compléter"); }
    public void fermer() { scanner.close(); }
}
