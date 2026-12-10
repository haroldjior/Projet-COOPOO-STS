// Acélie, Marc et Bélinda
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public class Ennemi extends Personnage {
    protected List <Action> actions = new ArrayList<>();
    protected int degats;
    private Action actionCourante;
    private static int COMMON_COUNTER = 0; 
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

    // ----------------------------------------------------
    // Ilan
    public List<Action> creationListeAction(List<Action> listeActions){
        listeActions.add(Action.ATTAQUE);
        listeActions.add(Action.DEFENSE);
        listeActions.add(Action.BONUS);
        listeActions.add(Action.MALUS);
        Collections.shuffle(listeActions);
        return listeActions;
    }
    // ----------------------------------------------------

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
                cible.recoitDegats(this.degats + BONUS_DEGATS);
                break;

            case MALUS:
                cible.setVulnerable(true);                         
                break;
        }
    
    }
}
