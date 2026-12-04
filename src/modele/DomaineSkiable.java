package modele;

import java.util.LinkedHashMap;
import java.util.Map;

public class DomaineSkiable {
    private String nom;
    private final Map<Integer, Point> points = new LinkedHashMap<>();
    private final Map<Integer, Liaison> liaisons = new LinkedHashMap<>();

    public DomaineSkiable(String nom) {
        this.nom = nom;
    }
    public String getNom() {
        return nom;
    }

    public Map<Integer, Point> getPoints() {
    }

    public Map<Integer, Liaison> getLiaisons() {
        }

    public Point getPoint(int id) {

    }
    public Liaison getLiaison(int id) {

    }
    public void modifierNom(String nom){

    }

    public void ajouterPoint(Point point){

    }

    public void ajouterLiaison(Liaison liaison){

    }
    public void modifierEtatLiaison(int idLiaison, boolean estOuverte){

    }
    public void modifierEtatPoint(int idPoint, boolean estOuvert){
    }
}