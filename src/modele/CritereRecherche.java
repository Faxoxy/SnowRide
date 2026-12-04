package modele;

import java.util.ArrayList;
import java.util.List;

public class CritereRecherche {
    private List<String> niveauxAutorises = new ArrayList<>();
    private List<String> typesRemonteesAeviter = new ArrayList<>();
    private int dureeMax;
    private double distanceMax;

    public List<String> getNiveauxAutorises(){
        return List.copyOf(niveauxAutorises);
    }


    public void setNiveauxAutorises(List<String> valeurs){
        niveauxAutorises = new ArrayList<>(valeurs);
    }

    public List<String> getTypesRemonteesAeviter(){

        return List.copyOf(typesRemonteesAeviter); }

    public void setTypesRemonteesAeviter(List<String> valeurs){
    typesRemonteesAeviter = new ArrayList<>(valeurs);

    }

    public int getDureeMax() {
        return dureeMax;
    }

    public void setDureeMax(int dureeMax) {
        this.dureeMax = dureeMax;
    }
    public double getDistanceMax() {
        return distanceMax;
    }

    public void setDistanceMax(double distanceMax) {
        this.distanceMax = distanceMax;
    }

    public boolean estCompatible(Liaison liaison){

    }
}
