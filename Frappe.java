import java.util.List;

/** 
 * Frappe est une des cartes de bases du jeu
 * Attaque qui coûte 1 energie et qui inflige 6 dégâts à 1 ennemi au choix
 * Améliorée : 9 dégâts
 * 
 * @author Ilan GUERIZEC (Tout le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
public class Frappe extends Carte{
    
    public Frappe(){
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
        int degatsInfliges = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsInfliges = (int) Math.round(degatsInfliges * 0.75);
        }
        ennemi.recoitDegats(degatsInfliges);
        System.out.println("Vous avez infligé " + degatsInfliges + " dégâts à l'ennemi " + ((Ennemi) ennemi).getVersion() + ".");
    }

    public void effet(Personnage ennemi, Personnage joueur){
        if (ennemi instanceof Ennemi){
            int degatsInfliges = this.degats + joueur.getForce();
            if (joueur.getAffaibli()){
                degatsInfliges = (int) Math.round(degatsInfliges * 0.75);
            }
            ennemi.recoitDegats(degatsInfliges);
            System.out.println("Vous avez infligé " + degatsInfliges + " dégâts à l'ennemi "
            + ((Ennemi) ennemi).getVersion() + ".");
        }
    }
    /** 
     * redifinition de toString pour afficher les informations de la carte
     * @see java.lang.Object#toString()
     * @author Ilan GUERIZEC 
     * @author Bélinda KUBICKI
     */
    @Override
    public String toString(){
        return "========================\n"
         + "FRAPPE\n"
         + "Coûte 1 d'énergie\n"
         + "Inflige " + this.degats + " degats\n"
         + "========================";
    }
}
