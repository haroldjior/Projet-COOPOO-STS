import java.util.List;

/**
 * Blindage est un des 2 pouvoirs disponibles dans le jeu
 * Pouvoir qui coûte 2 et qui donne 2 de dextérité au joueur
 * Améliorée : 3 de dextérité
 * 
 * @author Ilan GUERIZEC (Tout le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
public class Blindage extends Carte {
    
    public Blindage(){
        super();
        this.energie = 2;
        this.dexterite = 2;
        this.typeCarte = TypeCarte.POUVOIR;
        this.cible = false;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.dexterite = 3;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Ajoute la dextérité au joueur en prenant en compte sa valeur de dextérité déjà aquise
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur){
                personnage.setDexterite(personnage.getDexterite() + this.dexterite);
                System.out.println("Vous avez gagné " + this.dexterite + " de dexterité");
            }
        }
    }

    public void effet(Personnage joueur){
        joueur.setDexterite(joueur.getDexterite() + this.dexterite);
        System.out.println("Vous avez gagné " + this.dexterite + " de dexterité");
    }
    /** 
     * redifinition de toString pour afficher les informations de la carte
     * @see java.lang.Object#toString()
     * @author Ilan GUERIZEC 
     * @author Bélinda KUBICKI
     */
    public String toString(){
        return "========================\n"
        +"BLINDAGE\n"
        + "Coûte 2 d'énergie\n"
        + "Gagnez "+ this.dexterite +" de dexterite\n"
        + "========================";
    }
}
