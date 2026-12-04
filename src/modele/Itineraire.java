package modele;

import java.util.ArrayList;
import java.util.List;

public class Itineraire {
    private List<Liaison> liaisons;
    private int dureeTotale;
    private double distanceTotale;
    private boolean estBoucle;

    public Itineraire() {
        this.liaisons = new ArrayList<>();
        this.dureeTotale = 0;
        this.distanceTotale = 0.0;
        this.estBoucle = false;
    }

    public void ajouterLiaison(Liaison liaison) {
        this.liaisons.add(liaison);
        this.dureeTotale = calculerDureeTotale();
        this.distanceTotale = calculerDistanceTotale();
    }

    public int calculerDureeTotale() {
        int total = 0;
        for (Liaison l : liaisons) {
            total += l.getDuree();
        }
        return total;
    }

    public double calculerDistanceTotale() {
        double total = 0.0;
        for (Liaison l : liaisons) {
            total += l.getDistance();
        }
        return total;
    }

    public int compterDescentes() {
        int nbDescentes = 0;
        for (Liaison l : liaisons) {
            if (l.estPiste()) {
                nbDescentes++;
            }
        }
        return nbDescentes;
    }

    public List<Liaison> getLiaisons() {
        return liaisons;
    }

    public int getDureeTotale() {
        return dureeTotale;
    }

    public double getDistanceTotale() {
        return distanceTotale;
    }

    public boolean estBoucle() {
        return estBoucle;
    }

    public void setEstBoucle(boolean estBoucle) {
        this.estBoucle = estBoucle;
    }

    @Override
    public String toString() {
        String texte = "Itinéraire (" + dureeTotale + " min, " + distanceTotale + " km, " + compterDescentes() + " descente(s)) :\n";
        for (Liaison l : liaisons) {
            texte += "  -> " + l.toString() + "\n";
        }
        return texte;
    }
}