import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Joueur est une classe fille de personnage
 * un joueur a 4 listes de cartes associées : une pioche, un deck (comprennant toutes ses cartes), une main avec les cartes jouables pendant le tour et une défausse
 * le joueur a un compteur d'argent qui augmente quand il elimine un ennemi et qui lui sert à acheter dans la boutique
 * le joueur a un compteur d'énergie qui lui permet de jouer ses cartes
 * 
 * @author Thomas MAYORAL
 * @author Ilan GUERIZEC
 * @author Nathan MENANTEAU-PION
 */
public class Joueur extends Personnage {
    private int argent;
    private int energie;
    private int  energieMax;
    private List<Carte>pioche;
    private List <Carte> deck;
    private List <Carte> defausse;
    private List <Carte> main;

    public Joueur() {
        super(80);
        this.energieMax = 3;
        this.argent = 99;
        this.energie = this.energieMax;
        this.pioche = new ArrayList<>();
        this.deck = new ArrayList<>();
        this.defausse = new ArrayList<>();
        this.main = new ArrayList<>();
        creationDeck();
    }

    public int getEnergie() {
        return energie;
    }

    public int getEnergieMax() {
        return energieMax;
    }

    public int getArgent() {
        return argent;
    }

    public void setArgent(int argent) {
        this.argent = argent;
    }

    public void setEnergie(int energie) {
        this.energie = energie;
    }

    public void setEnergieMax(int energieMax) {
        this.energieMax = energieMax;
    }

    public List<Carte> getPioche() {
        return pioche;
    }

    public void setPioche (List <Carte> pioche){
        for (Carte carte : pioche) {
            this.pioche.add(carte);
        }
    }

    public List<Carte> getDeck() {
        return deck;
    }

    public List<Carte> getDefausse() {
        return defausse;
    }

    public List<Carte> getMain() {
        return main;
    }

    /**
     * crée le deck au début de la partie avec 5 frappes et 4 défenses
     * @author Ilan GUERIZEC
     */
    public void creationDeck(){
        for (int i = 0; i < 5; i++) {
            ajouterCarteDeck(new Frappe());
        }
        for (int i = 0; i < 4; i++) {
            ajouterCarteDeck(new Defense());
        }
        ajouterCarteDeck(new Vulnerabilite());
    }


    public void ajouterCarteDeck(Carte carte) {
        deck.add(carte);
    }

    public void retirerCarteDeck(Carte carte)
    {
        deck.remove(carte);
    }   

    /**
     * pioche une carte aléatoire de la liste pioche
     * recréé une pioche à partir de la défausse mélangée si la pioche est vide
     * @author Thomas MAYORAL
     */
    public void piocher(){
        if (!pioche.isEmpty()) {
            Random random = new Random();
            int index = random.nextInt(pioche.size());
            Carte cartePiochee = pioche.get(index);
            main.add(cartePiochee);
            pioche.remove(index);
        } else {
            // Si la pioche est vide, on mélange la défausse pour créer une nouvelle pioche
            if (!defausse.isEmpty()) {
                pioche.addAll(defausse);
                defausse.clear();
                Collections.shuffle(pioche);
                Random random = new Random();
                int index = random.nextInt(pioche.size());
                Carte cartePiochee = pioche.get(index);
                main.add(cartePiochee);
                pioche.remove(index);

            } else {
                // Si la défausse est également vide, on ne peut pas piocher plus de cartes
                System.out.println("Vous n'avez plus de cartes à piocher.");
            }
        }
    }


    /**
     * crée la main du joueur, doit être utilisée au début du tour
     * @auhtor Thomas MAYORAL
     */
    public void piocherMain() {
        for (int i = 0; i < 5; i++) {
            piocher();
        }
    }

    /**
     * permet de faire passer une carte de la main à la défausse
     * @param carte
     * @author Thomas MAYORAL
     */
    public void defausserCarte(Carte carte) {
        defausse.add(carte);
        main.remove(carte);
    }

    /**
     * permet de défausser toute la main, à utiliser à la fin du tour
     * @auhtor Thomas MAYORAL
     */
    public void defausserMain() {
        defausse.addAll(main);
        main.clear();
    }

    /** 
     * permet d'afficher toutes les cartes de la main du joueur
     * @author Ilan GUERIZEC
    */
    public void afficherMain(){
        for (Carte carte : main) {
            System.out.println((main.indexOf(carte) + 1) + " -\n" + carte.toString());
        }
    }

    /**
     * @auhtor Thomas MAYORAL
     */
    public void viderPioche(){
        pioche.clear();
    }

    /**
     * @author Thomas MAYORAL
     */
    public void viderDefausse(){
        defausse.clear();
    }

    /**
     * demande au joueur de choisir une carte à jouer ou de finir son tour
     * vérifie que le joueur possède assez d'énergie pour jouer la carte
     * soustrait l'énergie si la carte est jouée
     * défausse la carte jouée
     * @param joueur
     * @return carte
     * @author Thomas MAYORAL
     */
    public Carte jouerCarte(Joueur joueur) {
        List<Carte> main = joueur.getMain();
        
        System.out.println("Choisissez une carte à jouer, ou entrez 0 pour passer votre tour\n");
        while (true) {
            int choix = Salle.saisieEntier();
            if (choix == 0) {
                return null;
            }
            if (choix < 1 || choix > main.size()) {
                System.out.println("Choix invalide.");
            } else if (main.get(choix - 1).getEnergie() > joueur.getEnergie()) {
                System.out.println("Vous n'avez pas assez d'énergie pour jouer cette carte.");
            } else {
                Carte carte = main.get(choix - 1);
                joueur.setEnergie(joueur.getEnergie() - carte.getEnergie());
                defausserCarte(carte);
                return carte;
            }
        }
    }

    /** 
     * Retourne une représentation textuelle du joueur, incluant ses points de vie, son bouclier,
     * son energie, sa force, sa dextérité, sa vulnérabilité et son état d'affaiblissement.
     * @return une chaîne de caractères représentant le joueur
     * @author Nathan MENANTEAU-PION
     */
    @Override
    public String toString(){
        return
            "# Joueur #\n"
            + getPv() + "/" + getPvMax() + " PV\n"
            + "Bouclier : " + getBouclier() + "\n"
            + "Energie : " + getEnergie() + "/" + getEnergieMax() + "\n"
            + "Force : " + getForce() + "\n"
            + "Dexterité " + getDexterite() + "\n"
            + "Vulnérable : " + getVulnerable() + "\n"
            + "Affaiblit : " + getAffaibli() + "\n";
    }
}

