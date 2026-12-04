package modele;

import java.util.ArrayList;
import java.util.List;

public class CritereRecherche {
    private List<String> niveauxAutorises;
    private List<String> typesRemonteesEvites;
    private String modeOptimisation;
    private int dureeMax;
    private double distanceMax;
    private boolean parcoursEnBoucle;

    public CritereRecherche() {
        this.niveauxAutorises = new ArrayList<>();
        this.typesRemonteesEvites = new ArrayList<>();
        this.modeOptimisation = "DUREE";
        this.dureeMax = 0; //si 0 pas de lim
        this.distanceMax = 0.0; //idem 
        this.parcoursEnBoucle = false;
    }

    public boolean estCompatible(Liaison liaison) {
        if (!liaison.estPraticable()) {//liaison ferme/point pour pas passer
            return false;
        }

        if (liaison.estPiste()) {
            Piste piste = (Piste) liaison;
            //si liste niveaux autorises pas vide, niveau de la piste doit etre dedans
            if (!niveauxAutorises.isEmpty() && !niveauxAutorises.contains(piste.getNiveau())) {
                return false;
            }
        } else {
            Remontee remontee = (Remontee) liaison;
            //si type de remonte est dans liste de remonte a eviter on ignore
            if (typesRemonteesEvites.contains(remontee.getTypeRemontee())) {
                return false;
            }
        }

        return true;
    }

    public void ajouterNiveauAutorise(String niveau) {
        this.niveauxAutorises.add(niveau);
    }

    public void ajouterTypeRemonteeEvite(String type) {
        this.typesRemonteesEvites.add(type);
    }

    public List<String> getNiveauxAutorises() {
        return niveauxAutorises;
    }

    public void setNiveauxAutorises(List<String> niveauxAutorises) {
        this.niveauxAutorises = niveauxAutorises;
    }

    public List<String> getTypesRemonteesEvites() {
        return typesRemonteesEvites;
    }

    public void setTypesRemonteesEvites(List<String> typesRemonteesEvites) {
        this.typesRemonteesEvites = typesRemonteesEvites;
    }

    public String getModeOptimisation() {
        return modeOptimisation;
    }

    public void setModeOptimisation(String modeOptimisation) {
        this.modeOptimisation = modeOptimisation;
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

    public boolean isParcoursEnBoucle() {
        return parcoursEnBoucle;
    }

    public void setParcoursEnBoucle(boolean parcoursEnBoucle) {
        this.parcoursEnBoucle = parcoursEnBoucle;
    }
}