// Acélie, Marc, Bélinda et Ilan
/**
 * Représente un ennemi dans le jeu. Chaque ennemi possède un nombre de points de vie, un nombre de dégâts,
 * une liste d'actions possibles, ainsi qu'un état de bouclier, de force, de dextérité, de vulnérabilité et d'affaiblissement.
 *
 * @author Acélie
 * @author Marc
 * @author Bélinda
 * @author Ilan
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * Représente un ennemi dans le jeu. Chaque ennemi possède un nombre de points de vie, un nombre de dégâts,
 * une liste d'actions possibles, ainsi qu'un état de bouclier, de force, de dextérité, de vulnérabilité et d'affaiblissement.
 */
public class Ennemi extends Personnage {
    protected List <Action> actions = new ArrayList<>();
    protected int degats;
    private Action actionCourante;
    public static int COMMON_COUNTER = 1; 
    private int version;
    private int indexAction = 0;
    private static final int BONUS_DEGATS = 2;
    private static final int BOUCLIER_DEFENSE = 5;

    /**
     * Initialise un ennemi avec ses points de vie maximum, ses dégâts de base,
     * sa liste d'actions mélangée, sa première action courante et son numéro de version.
     *
     * @param p_pvMax  le nombre maximal de points de vie
     * @param p_degats la valeur de dégâts de base de l'ennemi
     */

   public Ennemi(int p_pvMax, int p_degats) {
        super(p_pvMax);
        this.degats = p_degats;
        this.actions = creationListeAction(actions);
        this.indexAction = 0;
        this.actionCourante = this.actions.get(0);

        this.version = COMMON_COUNTER ;
        COMMON_COUNTER = COMMON_COUNTER +1;
    }

        //version du constructeur pour les tests avec une liste d'actions dans un ordre connu
       public Ennemi(int p_pvMax, int p_degats, List<Action> actions) {
        super(p_pvMax);
        this.degats = p_degats;
        this.indexAction = 0;
        this.actions = actions;
        this.actionCourante = this.actions.get(0);
        this.version = COMMON_COUNTER ;
        COMMON_COUNTER = COMMON_COUNTER +1;
    }
    /**
     * Ajoute les actions de base à la liste donnée et mélange leur ordre.
     *
     * @param listeActions la liste à remplir et mélanger
     * @return la liste d'actions mélangée
     */

    public List<Action> creationListeAction(List<Action> listeActions){
        listeActions.add(Action.ATTAQUE);
        listeActions.add(Action.DEFENSE);
        listeActions.add(Action.BONUS);
        listeActions.add(Action.MALUS);
        Collections.shuffle(listeActions);
        return listeActions;
    }

    //créé une liste sans mélange pour pouvoir faire les test en sachant quelle action est la prochaine
    public List<Action> setListeActionPourTests(List<Action> listeActions){
        listeActions.clear();
        listeActions.add(Action.ATTAQUE);
        listeActions.add(Action.DEFENSE);
        listeActions.add(Action.BONUS);
        listeActions.add(Action.MALUS);
        this.indexAction = 0;
        this.actionCourante = listeActions.get(0);
        return listeActions;
}

    /**
     * Met à jour l'action courante de l'ennemi en fonction de son index dans la liste d'actions.
     *
     * @return l'action courante de l'ennemi
     */

    public Action getAction(){
        actionCourante = actions.get(indexAction);
        return actionCourante;
    }

    /**
     * Retourne les dégâts de l'ennemi.
     * @return les dégâts de l'ennemi
     */
    public int getDegats(){
        return degats;
    }

    /**
     * Retourne le bonus de dégâts appliqué par l'ennemi lorsqu'il utilise l'action BONUS.
     * @return le bonus de dégâts
     */
    public static int getBonusDegats(){
        return BONUS_DEGATS;
    }

    /**
     * Retourne la valeur de bouclier appliquée par l'ennemi lorsqu'il utilise l'action DEFENSE.
     * @return la valeur de bouclier
     */

    public static int getBouclierDefense(){
        return BOUCLIER_DEFENSE;
    }

    /**
     * Met à jour les dégâts de l'ennemi.
     * @param d la nouvelle valeur de dégâts
     */
    public void setDegats (int d){
        this.degats = d;
    
    }

/**
 * Retourne l'action suivante de l'ennemi sans la mettre à jour.
 * @return l'action suivante de l'ennemi
 */
    public Action getProchaineAction() {
        int indexTmp = (indexAction+1) % actions.size();
        return actions.get(indexTmp);
        }

    /**
     * Retourne le numéro de version de l'ennemi.
     * @return le numéro de version de l'ennemi
     */
    public int getVersion(){
        return this.version;
    }

    /**
     * Met à jour l'action courante de l'ennemi en passant à l'action suivante dans la liste d'actions.
     * @return l'action courante mise à jour de l'ennemi
     */
    public Action prochaineAction() {
        indexAction = (indexAction + 1) % actions.size();
        actionCourante = actions.get(indexAction);
        return actionCourante;
    }
    /**  
     * Applique l'action courante de l'ennemi sur la cible donnée.
     * @param cible le personnage cible de l'action de l'ennemi
     */

    public void attaquer(Personnage cible) {
        switch (actionCourante) {
            case ATTAQUE:
                int degatsReels = this.degats + getForce();
                if (this.getAffaibli()==true){
                    degatsReels = (int) Math.round(degatsReels*0.75);
                }
                cible.recoitDegats(degatsReels);                  
                break;

            case DEFENSE:
                setBouclier(getBouclier() + BOUCLIER_DEFENSE);
                break;

            case BONUS:
                setForce(getForce() + BONUS_DEGATS);
                break;

            case MALUS:
                cible.setAffaibli(true);
                break;
        }
    
    }

    /** 
     * Retourne une représentation textuelle de l'ennemi, incluant ses points de vie, son bouclier,
     * sa prochaine action, sa force, sa dextérité, sa vulnérabilité et son état d'affaiblissement.
     * @return une chaîne de caractères représentant l'ennemi
     * @author Nathan MENANTEAU-PION
     */
    @Override
    public String toString(){
        String string = 
            "# Ennemi " + getVersion() + " #\n"
            +"de type : " + this.getClass().getSimpleName() + "\n"
            + getPv() + "/" + getPvMax() + " PV\n"
            + "Bouclier : " + getBouclier() + "\n";
        if (getAction() == Action.ATTAQUE){
            string = string 
                + "Prochaine action : inflige " + (getDegats() + getForce()) + " dégâts au joueur\n";    
        }
        else if (getAction() == Action.DEFENSE) {
            string = string
                + "Prochaine action : gagne " + (getBouclierDefense() + getDexterite()) + " de bouclier\n";
        }
        else if (getAction() == Action.BONUS){
            string = string
                + "Prochaine action : gagne " + getBonusDegats() + " de force\n";
        }
        else if (getAction() == Action.MALUS) {
            string = string
                + "Prochaine action : applique affaibli au joueur\n";
        }
        string = string
                + "Force : " + getForce() + "\n"
                + "Dexterité " + getDexterite() + "\n"
                + "Vulnérable : " + getVulnerable() + "\n"
                + "Affaiblit : " + getAffaibli() + "\n";

        return string;
    }
}
