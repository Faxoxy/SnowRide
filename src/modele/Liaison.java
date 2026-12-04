package modele;

public abstract class Liaison {
    private final int id;
    private String nom;
    private final Point origine;
    private final Point destination;
    private int duree;
    private double distance;
    private boolean estOuverte;

    protected Liaison(int id, String nom, Point origine, Point destination,
                      int duree, double distance, boolean estOuverte) {
        this.id = id;
        this.nom = nom;
        this.origine = origine;
        this.destination = destination;
        this.duree = duree;
        this.distance = distance;
        this.estOuverte = estOuverte;
    }

    public int getId(){

    }
    public String getNom(){

    }
    public Point getOrigine(){

    }
    public Point getDestination(){

    }
    public int getDuree(){

    }
    public double getDistance(){

    }
    public boolean estPraticable(){

    }
    public boolean estOuverte(){

    }

    public void ouvrir(){

    }
    public void fermer(){

    }
    public void modifierNom(String nom) {

    }
    public void modifierDuree(int duree){

    }
    public void modifierDistance(double distance){

    }


    public abstract boolean estPiste();
}
