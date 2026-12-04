package modele;

public class Remontee extends Liaison {
    private String typeRemontee;

    public Remontee(int id, String nom, Point origine, Point destination, int duree, double distance, boolean estOuverte, String typeRemontee) {
        super(id, nom, origine, destination, duree, distance, estOuverte);
        this.typeRemontee = typeRemontee;
    }

    @Override
    public boolean estPiste() {
        return false;
    }

    public String getTypeRemontee() {
        return typeRemontee;
    }

    @Override
    public String toString() {
        return "[Remontee " + id + "] " + nom + " (" + typeRemontee + ") : " + origine.getId() + " -> " + destination.getId() + " | " + duree + " min, " + distance + " km, " + (estOuverte ? "OUVERTE" : "FERMEE");
    }
}