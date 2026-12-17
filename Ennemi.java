// Acélie, Marc, Bélinda et Ilan
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public class Ennemi extends Personnage {
    protected List <Action> actions = new ArrayList<>();
    protected int degats;
    private Action actionCourante;
    public static int COMMON_COUNTER = 1; 
    private int version;
    private int indexAction = 0;
    private static final int BONUS_DEGATS = 2;
    private static final int BOUCLIER_DEFENSE = 5;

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

    public Action getAction(){
        actionCourante = actions.get(indexAction);
        return actionCourante;
    }

    public int getDegats(){
        return degats;
    }

    public static int getBonusDegats(){
        return BONUS_DEGATS;
    }

    public static int getBouclierDefense(){
        return BOUCLIER_DEFENSE;
    }

    public void setDegats (int d){
        this.degats = d;
    
    }


    public Action getProchaineAction() {
        int indexTmp = (indexAction+1) % actions.size();
        return actions.get(indexTmp);
        }

    public int getVersion(){
        return this.version;
    }

    public Action prochaineAction() {
        indexAction = (indexAction + 1) % actions.size();
        actionCourante = actions.get(indexAction);
        return actionCourante;
    }

    public void attaquer(Personnage cible) {
        switch (actionCourante) {
            case ATTAQUE:
                cible.recoitDegats(this.degats);                  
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

    @Override
    public String toString(){
        String string = 
            "# Ennemi " + getVersion() + " #\n"
            + getPv() + "/" + getPvMax() + " PV\n"
            + "Bouclier : " + getBouclier() + "\n";
        if (getAction() == Action.ATTAQUE){
            string = string 
                + "Prochaine action : inflige " + getDegats() + " dégâts au joueur\n";    
        }
        else if (getAction() == Action.DEFENSE) {
            string = string
                + "Prochaine action : gagne " + getBouclierDefense() + " de bouclier\n";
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
