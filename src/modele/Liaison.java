package modele;

public abstract class Liaison {
    protected int id;
    protected String nom;
    protected Point origine;
    protected Point destination;
    protected int duree;
    protected double distance;
    protected boolean estOuverte;

    public Liaison(int id, String nom, Point origine, Point destination, int duree, double distance, boolean estOuverte) {
        this.id = id;
        this.nom = nom;
        this.origine = origine;
        this.destination = destination;
        this.duree = duree;
        this.distance = distance;
        this.estOuverte = estOuverte;
    }

    public void ouvrir() {
        this.estOuverte = true;
    }

    public void fermer() {
        this.estOuverte = false;
    }

    public boolean estPraticable() {
        return estOuverte && origine.estOuvert() && destination.estOuvert();
    }

    public abstract boolean estPiste();

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public Point getOrigine() {
        return origine;
    }

    public Point getDestination() {
        return destination;
    }

    public int getDuree() {
        return duree;
    }

    public double getDistance() {
        return distance;
    }

    public boolean estOuverte() {
        return estOuverte;
    }
}