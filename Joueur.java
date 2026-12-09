// Thomas

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Joueur extends Personnage {
    private int argent;
    private int energie;
    private int  energieMax;
    private List<Carte>pioche;
    private List <Carte> deck;
    private List <Carte> defausse;
    private List <Carte> main;
    Scanner scanner = new Scanner(System.in);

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
        this.pioche = pioche;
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

    public void piocherMain() {
        for (int i = 0; i < 5; i++) {
            piocher();
        }
    }

    public void defausserCarte(Carte carte) {
        defausse.add(carte);
        main.remove(carte);
    }

    public void defausserMain() {
        defausse.addAll(main);
        main.clear();
    }


    public Carte jouerCarte(Joueur joueur) {
        List<Carte> main = joueur.getMain();
        for (int i = 0; i < main.size(); i++) {
            System.out.println((i + 1) + " -\n " + main.get(i).toString());
        }
        System.out.println("Choisissez une carte à jouer, ou entrez 0 pour passer votre tour :");
        while (true) {
            int choix = scanner.nextInt();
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
}

