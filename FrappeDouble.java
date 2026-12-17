/**
 * Frappe double est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 1 et qui inflige 6 dégâts 2 fois à 1 ennemi au choix
 * Améliorée : 9 dégâts 2 fois
 * 
 * @author Ilan GUERIZEC
 */
import java.util.List;

public class FrappeDouble extends Carte {
    
    public FrappeDouble(){
        super();
        this.degats = 6;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.cible = true;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.degats = 9;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Le joueur choisit une cible
     * Récupèr le joueur dans la liste puis inflige les dégâts à l'ennemi 
     * en prenant en compte la force du joueur
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        Personnage ennemi = Combat.choixCible(personnages);
        Personnage joueur = null;
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur){
                joueur = personnage;
                break;
            }
        }
        ennemi.recoitDegats(this.degats + joueur.getForce());
        ennemi.recoitDegats(this.degats + joueur.getForce());

        System.out.println("Vous avez infligé " + (this.degats + joueur.getForce()) + "dégâts 2 fois à l'ennemi " + ((Ennemi)ennemi).getVersion());
    }

    public void effet(Personnage ennemi, Personnage joueur){
        ennemi.recoitDegats(this.degats + joueur.getForce());
        ennemi.recoitDegats(this.degats + joueur.getForce());

        System.out.println("Vous avez infligé " + (this.degats + joueur.getForce()) + "dégâts 2 fois à l'ennemi " + ((Ennemi)ennemi).getVersion());
    }

    @Override
    public String toString(){
        return "========================\n"
            + "FRAPPE DOUBLE\n"
            + "Coûte 1 d'énergie\n"
            + "Ingligez" + this.degats + " degats 2 fois\n"
            + "========================";
    }
}
