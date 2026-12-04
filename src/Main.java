import modele.CritereRecherche;
import modele.DomaineSkiable;
import modele.Itineraire;
import modele.Piste;
import modele.Point;
import modele.Remontee;

public class Main {
    public static void main(String[] args) {
        //creation mini domaine sans passer par dossier data car pas coder encore
        DomaineSkiable domaine = new DomaineSkiable("Mini Station");

        Point p1 = new Point(1, "Depart Village", 1400, "DEPART_REMONTEE", true);
        Point p2 = new Point(2, "Intermediaire", 1650, "INTERSECTION", true);
        Point p3 = new Point(3, "Sommet Mini", 1900, "ARRIVEE_REMONTEE", true);

        domaine.ajouterPoint(p1);
        domaine.ajouterPoint(p2);
        domaine.ajouterPoint(p3);

        Remontee r101 = new Remontee(101, "Tapis Mini", p1, p2, 4, 0.5, true, "TAPIS");
        Remontee r102 = new Remontee(102, "Telesiege Mini", p2, p3, 6, 1.0, true, "TELESIEGE");
        Piste piste201 = new Piste(201, "Verte Debutant", p2, p1, 5, 0.7, true, "VERTE", "ALPINE");
        Piste piste203 = new Piste(203, "Rouge Directe Mini", p3, p1, 8, 1.8, true, "ROUGE", "ALPINE");

        domaine.ajouterLiaison(r101);
        domaine.ajouterLiaison(r102);
        domaine.ajouterLiaison(piste201);
        domaine.ajouterLiaison(piste203);

        System.out.println("1. DOMAINE ET GRAPHES");
        System.out.println(domaine);
        System.out.println("Liaisons sortantes du point 2 : " + p2.getLiaisonsSortantes().size() + " (attendu : 2)");
        System.out.println("Denivele piste 203 : " + piste203.calculerDenivele() + " m (attendu : 500)");

        System.out.println("\n2. PRATICABILITE ET FERMETURE");
        System.out.println("Piste 201 praticable (tout ouvert) : " + piste201.estPraticable() + " (attendu : true)");
        domaine.modifierEtatPoint(2, false);
        System.out.println("Piste 201 praticable (point 2 ferme) : " + piste201.estPraticable() + " (attendu : false)");
        domaine.modifierEtatPoint(2, true);
        System.out.println("Piste 201 praticable (point 2 rouvert) : " + piste201.estPraticable() + " (attendu : true)");

        System.out.println("\n3. ITINERAIRE");
        Itineraire itineraire = new Itineraire();
        itineraire.ajouterLiaison(r101);
        itineraire.ajouterLiaison(r102);
        itineraire.ajouterLiaison(piste203);
        System.out.println(itineraire);
        System.out.println("Attendu : 18 min, 3.3 km, 1 descente");

        System.out.println("\n4. CRITERES DE RECHERCHE");
        CritereRecherche critere = new CritereRecherche();
        critere.ajouterNiveauAutorise("VERTE");
        critere.ajouterNiveauAutorise("BLEUE");
        critere.ajouterTypeRemonteeEvite("TELESIEGE");

        System.out.println("r101 (TAPIS) compatible : " + critere.estCompatible(r101) + " (attendu : true)");
        System.out.println("r102 (TELESIEGE) compatible : " + critere.estCompatible(r102) + " (attendu : false)");
        System.out.println("piste201 (VERTE) compatible : " + critere.estCompatible(piste201) + " (attendu : true)");
        System.out.println("piste203 (ROUGE) compatible : " + critere.estCompatible(piste203) + " (attendu : false)");
    }
}