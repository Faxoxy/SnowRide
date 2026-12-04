package modele;

public class Piste extends Liaison {
    private String niveau;
    private String typePiste;

    public Piste(int id, String nom, Point origine, Point destination, int duree, double distance, boolean estOuverte, String niveau, String typePiste) {
        super(id, nom, origine, destination, duree, distance, estOuverte);
        this.niveau = niveau;
        this.typePiste = typePiste;
    }

    public String getNiveau() {

    }
    public String getTypePiste(){

    }
    public void modifierNiveau(String niveau){

    }
    public void modifierTypePiste(String typePiste){

    }

    public int calculerDenivele() {

    }
    @Override public boolean estPiste(){
    }
}
