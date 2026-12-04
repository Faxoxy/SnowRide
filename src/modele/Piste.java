package modele;

public class Piste extends Liaison {
    private String niveau;
    private String typePiste;

    public Piste(int id, String nom, Point origine, Point destination, int duree, double distance, boolean estOuverte, String niveau, String typePiste) {
        super(id, nom, origine, destination, duree, distance, estOuverte);
        this.niveau = niveau;
        this.typePiste = typePiste;
    }

    public int calculerDenivele() {
        return origine.getAltitude() - destination.getAltitude();
    }

    @Override
    public boolean estPiste() {
        return true;
    }

    public String getNiveau() {
        return niveau;
    }

    public String getTypePiste() {
        return typePiste;
    }

    @Override
    public String toString() {
        return "[Piste " + id + "] " + nom + " (" + niveau + ", " + typePiste + ") : " + origine.getId() + " -> " + destination.getId() + " | " + duree + " min, " + distance + " km, " + (estOuverte ? "OUVERTE" : "FERMEE");
    }
}