package controleur;

import algorithmes.AnalyseurFermeture;
import algorithmes.RechercheBoucle;
import algorithmes.RechercheItineraire;
import modele.DomaineSkiable;
import persistance.ChargeurDomaine;
import persistance.DonneesInvalidesException;
import vue.VueConsole;
import java.io.IOException;
import java.nio.file.Path;

public class ControleurSnowRide {
    private final VueConsole vue;
    private final ChargeurDomaine chargeur;
    private final RechercheItineraire rechercheItineraire;
    private final RechercheBoucle rechercheBoucle;
    private final AnalyseurFermeture analyseurFermeture;
    private DomaineSkiable domaineCourant;

    public ControleurSnowRide() {

    }

    public void demarrer() {

    }

    public void chargerDomaine(Path chemin){

    }

    public void gererModeUsager(){

    }
    public void gererModeGestionnaire(){

    }
}
