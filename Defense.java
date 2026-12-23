import java.util.List;

/**
 * Défense est une des cartes de bases du jeu
 * Compétence qui coûte 1 et qui donne 5 de bouclier au joueur
 * Améliorée : 8 de bouclier
 * 
 * @author Ilan GUERIZEC (Tout le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
public class Defense extends Carte {

    public Defense(){
        super();
        this.bouclier = 5;
        this.typeCarte = TypeCarte.COMPETENCE;
        this.cible = false;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.bouclier = 8;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Applique le bouclier au joueur en prenant en compte sa dexterité
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur){
                personnage.setBouclier(personnage.getBouclier() + this.bouclier + personnage.getDexterite());
                System.out.println("Vous avez gagné " + (this.bouclier + personnage.getDexterite()) + " de bouclier");
            }
        }
    }

    public void effet(Personnage joueur){
        joueur.setBouclier(joueur.getBouclier() + (this.bouclier + joueur.getDexterite()));
        System.out.println("Vous avez gagné " + (this.bouclier + joueur.getDexterite()) + " de bouclier");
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
        + "DEFENSE\n"
        + "Coûte 1 d'énergie\n"
        + "Gagnez " + this.bouclier + " de bouclier"
        + "\n========================";
    }
}
