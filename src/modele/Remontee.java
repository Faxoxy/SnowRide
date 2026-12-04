package modele;

public class Remontee extends Liaison {
    private String typeRemontee;

    public Remontee(int id, String nom, Point origine, Point destination, int duree, double distance, boolean estOuverte, String typeRemontee) {
        super(id, nom, origine, destination, duree, distance, estOuverte);
        this.typeRemontee = typeRemontee;
    }

    public String getTypeRemontee(){

    }
    public void modifierTypeRemontee(String typeRemontee){

    }
    @Override public boolean estPiste(){

    }
}
