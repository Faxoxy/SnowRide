package modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Point {
    private final int id;
    private String nom;
    private int altitude;
    private String type;
    private boolean estOuvert;
    private final List<Liaison> liaisonsSortantes = new ArrayList<>();
    private final List<Liaison> liaisonsEntrantes = new ArrayList<>();

    public Point(int id, String nom, int altitude, String type, boolean estOuvert) {
        this.id = id;
        this.nom = nom;
        this.altitude = altitude;
        this.type = type;
        this.estOuvert = estOuvert;
    }

    public int getId(){

    }
    public String getNom(){

    }
    public int getAltitude(){

    }
    public String getType(){

    }
    public boolean estOuvert(){

    }
    public List<Liaison> getLiaisonsSortantes(){

    }

    public List<Liaison> getLiaisonsEntrantes(){

    }

    public void ajouterLiaisonSortante(Liaison liaison){

    }
    public void ajouterLiaisonEntrante(Liaison liaison){

    }
    public void retirerLiaisonSortante(Liaison liaison) {

    }
    public void retirerLiaisonEntrante(Liaison liaison){

    }

    public void ouvrir(){

    }
    public void fermer() {

    }
    public void modifierNom(String nom){

    }
    public void modifierAltitude(int altitude){

    }
    public void modifierType(String type){

    }
}
