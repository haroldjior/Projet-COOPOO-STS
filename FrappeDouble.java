import java.util.List;

/**
 * Frappe double est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 1 et qui inflige 6 dégâts 2 fois à 1 ennemi au choix
 * Améliorée : 9 dégâts 2 fois
 * 
 * @author Ilan GUERIZEC (Tour le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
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
     * Récupère le joueur dans la liste puis inflige les dégâts 2 fois à l'ennemi 
     * en prenant en compte la force du joueur
     * (chaque coup est réduit de 25 % si le joueur est affaibli)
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

        int degatsParCoup = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsParCoup = (int) Math.round(degatsParCoup * 0.75);
        }

        ennemi.recoitDegats(degatsParCoup);
        ennemi.recoitDegats(degatsParCoup);

        System.out.println("Vous avez infligé " + degatsParCoup + " dégâts 2 fois à l'ennemi "
            + ((Ennemi) ennemi).getVersion() + ".");
    }

    public void effet(Personnage ennemi, Personnage joueur){
        int degatsParCoup = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsParCoup = (int) Math.round(degatsParCoup * 0.75);
        }

        ennemi.recoitDegats(degatsParCoup);
        ennemi.recoitDegats(degatsParCoup);

        System.out.println("Vous avez infligé " + degatsParCoup + " dégâts 2 fois à l'ennemi "
            + ((Ennemi) ennemi).getVersion() + ".");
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
            + "FRAPPE DOUBLE\n"
            + "Coûte 1 d'énergie\n"
            + "Infligez " + this.degats + " degats 2 fois\n"
            + "========================";
    }
}