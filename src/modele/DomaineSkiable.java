package modele;

import java.util.LinkedHashMap;
import java.util.Map;

public class DomaineSkiable {
    private String nom;
    private Map<Integer, Point> points;
    private Map<Integer, Liaison> liaisons;

    public DomaineSkiable(String nom) {
        this.nom = nom;
        this.points = new LinkedHashMap<>();
        this.liaisons = new LinkedHashMap<>();
    }

    public void ajouterPoint(Point point) {
        points.put(point.getId(), point);
    }

    public void ajouterLiaison(Liaison liaison) {
        liaisons.put(liaison.getId(), liaison);
        liaison.getOrigine().ajouterLiaisonSortante(liaison);
        liaison.getDestination().ajouterLiaisonEntrante(liaison);
    }

    public void modifierEtatPoint(int idPoint, boolean estOuvert) {
        Point point = points.get(idPoint);
        if (point != null) {
            if (estOuvert) {
                point.ouvrir();
            } else {
                point.fermer();
            }
        }
    }

    public void modifierEtatLiaison(int idLiaison, boolean estOuverte) {
        Liaison liaison = liaisons.get(idLiaison);
        if (liaison != null) {
            if (estOuverte) {
                liaison.ouvrir();
            } else {
                liaison.fermer();
            }
        }
    }

    public String getNom() {
        return nom;
    }

    public Map<Integer, Point> getPoints() {
        return points;
    }

    public Map<Integer, Liaison> getLiaisons() {
        return liaisons;
    }

    public Point getPoint(int id) {
        return points.get(id);
    }

    public Liaison getLiaison(int id) {
        return liaisons.get(id);
    }

    @Override
    public String toString() {
        return "Domaine " + nom + " (" + points.size() + " points, " + liaisons.size() + " liaisons)";
    }
}