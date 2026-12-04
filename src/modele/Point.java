package modele;

import java.util.ArrayList;
import java.util.List;

public class Point {
    private int id;
    private String nom;
    private int altitude;
    private String type;
    private boolean estOuvert;
    private List<Liaison> liaisonsSortantes;
    private List<Liaison> liaisonsEntrantes;

    public Point(int id, String nom, int altitude, String type, boolean estOuvert) {
        this.id = id;
        this.nom = nom;
        this.altitude = altitude;
        this.type = type;
        this.estOuvert = estOuvert;
        this.liaisonsSortantes = new ArrayList<>();
        this.liaisonsEntrantes = new ArrayList<>();
    }

    public void ajouterLiaisonSortante(Liaison liaison) {
        this.liaisonsSortantes.add(liaison);
    }

    public void ajouterLiaisonEntrante(Liaison liaison) {
        this.liaisonsEntrantes.add(liaison);
    }

    public void ouvrir() {
        this.estOuvert = true;
    }

    public void fermer() {
        this.estOuvert = false;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getAltitude() {
        return altitude;
    }

    public String getType() {
        return type;
    }

    public boolean estOuvert() {
        return estOuvert;
    }

    public List<Liaison> getLiaisonsSortantes() {
        return liaisonsSortantes;
    }

    public List<Liaison> getLiaisonsEntrantes() {
        return liaisonsEntrantes;
    }

    @Override
    public String toString() {
        String etat;
        if (estOuvert) {
            etat = "OUVERT";
        } else {
            etat = "FERME";
        }
        return "[" + id + "] " + nom + " (" + altitude + "m, " + type + ", " + etat + ")";
    }
}