/**
 * @author Acélie et Nathan et Thomas
 * Permet de créer une boutique où le joueur peut acheter, retirer ou améliorer des cartes de son deck
 */

import java.util.List;
import java.util.Random;
import java.util.ArrayList;

public class Boutique extends Salle {
    private List<Carte> etale;
    private static final int PRIX_CARTE = 50;
    private static final int NB_CARTES_ETALE = 3;
    Carte carteChoisie = new Carte();
    private boolean acheter = false;
    private boolean retirer = false;
    private boolean ameliorer = false;

/**
 * Constructeur de la classe Boutique
 * Initialise l'étalage avec un nombre fixe de cartes aléatoires du compendium
 */
    public Boutique() {
        super();
        this.etale = new ArrayList<>();
        creationEtale();
    }

    public List<Carte> getEtale() {
        return etale;
    }

    /**
     * Permet de créer l'étalage avec de nouvelles cartes aléatoires du compendium
     */

    public void creationEtale(){
        for (int i = 0; i < NB_CARTES_ETALE; i++) {
            Random random = new Random();
            int index = random.nextInt(Compendium.getCartes().size());
            etale.add(Compendium.getCartes().get(index).copier());
        }
    }

    /**
     * Permet d'afficher la boutique et de gérer les actions du joueur
     * @param joueur
     */

    public void afficherBoutique(Joueur joueur){
        
        int saisie = 0;
        while (saisie != 4) {
            System.out.println("palier " + Salle.palier + "!\n");
            System.out.println("étage " + Salle.etage + "!\n");
            System.out.println("=== Boutique ===\nPrix de l'action : 50 pièces\nPièces restantes : " + joueur.getArgent());
            System.out.println();
            if (acheter == false) {
                /*System.out.println("Cartes disponilbes à l'achat :");
                for (Carte carte : etale) {
                    System.out.println(carte.toString());
                    System.out.println();
                    }*/
                System.out.println("1 : Acheter une carte");
            }
            if (retirer == false) {
                System.out.println("2 : Retirer une carte");
            }
            if (ameliorer == false){
                System.out.println("3 : Ameliorer une carte");
            }
            System.out.println("4 : Quitter la boutique");
            
            saisie = Salle.saisieEntier();

            System.out.println();

            switch (saisie) {
                case 1:
                    if (acheter == false) {
                        achat(joueur);
                    }
                    else{
                        System.out.println("Vous avez deja fait cette action !");
                    }
                    break;
                case 2:
                    if (retirer == false) {
                        retirerCarte(joueur);
                    }
                    else{
                        System.out.println("Vous avez deja fait cette action !");
                    }
                    break;
                case 3:
                    if (ameliorer == false){
                        ameliorerCarte(joueur);
                    }
                    else{
                        System.out.println("Vous avez deja fait cette action");
                    }
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Saisie invalide\n");
            }
        }
    }


    /**
     * Permet au joueur d'acheter une carte parmi celles disponibles à l'étalage s'il a assez de pièces
     * @param joueur
     */
    public void achat(Joueur joueur) { // choisise une carte parmi les 3 ajoute a son deck et soustrait le prix de la carte a son nombre de piece
        Carte selection = carteChoisie.choixCarte(etale, "acheter");

        if (selection != null) {
            if (joueur.getArgent() >= PRIX_CARTE) {
                joueur.ajouterCarteDeck(selection);
                joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
                System.out.println("Vous avez acheté la carte: \n" + selection.toString());
                this.acheter = true;
            } else {
                System.out.println("Vous n'avez pas assez de pièces pour acheter cette carte.\n");
            }
        } else {
            System.out.println("Aucune carte sélectionnée.\n");
        }
    }   


    /**
     * Applique l'achat d'une carte déjà choisie (séparé de la saisie pour pouvoir être testé)
     * Ajoute la carte au deck et soustrait le prix si le joueur a assez de pièces
     * @param joueur le joueur qui achète
     * @param selection la carte choisie, null si le joueur est revenu en arrière
     */
    public void acheterCartePourTestAchat(Joueur joueur, Carte selection) {
        if (selection != null) {
            if (joueur.getArgent() >= PRIX_CARTE) {
                joueur.ajouterCarteDeck(selection);
                joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
                System.out.println("Vous avez acheté la carte: \n" + selection.toString());
                this.acheter = true;
            } else {
                System.out.println("Vous n'avez pas assez de pièces pour acheter cette carte.\n");
            }
        } else {
            System.out.println("Retour au menu de la boutique.\n");
        }
    }

    /**
     * Permet au joueur de retirer une carte de son deck s'il a assez de pièces
     * @param joueur
     */

    public void retirerCarte(Joueur joueur) { // joueur choisi une carte de son deck a retirer et sousrat le prix de la carte a son nombre de piece
        if (joueur.getArgent() < PRIX_CARTE){
            System.out.println("Pas assez de pièces\n");
            return;
       }

       Carte carteARetirer = joueur.getDeck().get(0).choixCarte(joueur.getDeck(), "retirer");
       joueur.retirerCarteDeck(carteARetirer);
       joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
       this.retirer = true;
    }

    /**
     * Vérifie que le joueur a assez de pièces pour payer une action de la boutique
     * @param joueur le joueur
     * @return true si le joueur peut payer, false sinon
     */
    public boolean peutPayer(Joueur joueur) {
    if (joueur.getArgent() >= PRIX_CARTE) {
        return true;
    } else {
        return false;
    }
}

    /**
     * Applique le retrait d'une carte déjà choisie (séparé de la saisie pour pouvoir être testé)
     * @param joueur le joueur
     * @param carteARetirer la carte choisie, null si le joueur est revenu en arrière
     */
    public void appliquerRetraitPourTest(Joueur joueur, Carte carteARetirer) {
        if (!peutPayer(joueur)) {
            System.out.println("Pas assez de pièces\n");
            return;
        }
        joueur.retirerCarteDeck(carteARetirer);
        joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
        this.retirer = true;
    }

    /**
     * Permet au joueur d'améliorer une carte de son deck s'il a assez de pièces
     * @param joueur
     */
    public void ameliorerCarte(Joueur joueur) { // jouer choisi une carte de son deck a ameliorer appele methode amélioration
        if(joueur.getArgent() >= PRIX_CARTE){
            List<Carte> cartesNonAmeliorees = new ArrayList<>();
            for (Carte carte : joueur.getDeck()) {
                if (!carte.getAmelioree()){
                    cartesNonAmeliorees.add(carte);
                }
            }
            Carte carteAAmeliorer = cartesNonAmeliorees.get(0).choixCarte(joueur.getDeck(), "ameliorer");
            carteAAmeliorer.amelioration();
            joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
            this.ameliorer = true;
            System.out.println("La carte à été améliorée :\n" + carteAAmeliorer.toString());
        } else {
            System.out.println("Pas assez de pièces\n");
            
        }
    }

     /**
     * Applique l'amélioration d'une carte déjà choisie (séparé de la saisie pour pouvoir être testé)
     * @param joueur le joueur
     * @param carteAAmeliorer la carte choisie, null si le joueur est revenu en arrière
     */
    public void appliquerAmeliorationPourTest(Joueur joueur, Carte carteAAmeliorer) {
        if (carteAAmeliorer == null) {
            System.out.println("Retour au menu de la boutique.\n");
            return;
        }
        if (!peutPayer(joueur)) {
            System.out.println("Pas assez de pièces\n");
            return;
        }
        carteAAmeliorer.amelioration();
        joueur.setArgent(joueur.getArgent() - PRIX_CARTE);
        this.ameliorer = true;
        System.out.println("La carte à été améliorée :\n" + carteAAmeliorer.toString());
    }


}
