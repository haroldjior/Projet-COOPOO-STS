import java.util.List;

/**
 * Musculation est un des 2 pouvoirs disponibles dans le jeu
 * Pouvoir qui coûte 2 et donne 2 de force au joueur
 * Améliorée : 3 de force
 * 
 * @author Ilan GUERIZEC (tout le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
public class Musculation extends Carte {
    
    public Musculation(){
        super();
        this.energie = 2;
        this.force = 2;
        this.typeCarte = TypeCarte.POUVOIR;
        this.cible = false;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.force = 3;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Ajoute la force au joueur en prenant en compte sa valeur de force déjà aquise
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur){
                personnage.setForce(personnage.getForce() + this.force);
                System.out.println("Vous avez gagné " + this.force + " de force");
                // Ester egg ----------------------------
                double rand = Math.random();
                if (rand <= 0.01){
                    System.out.print("My muscles are getting bigger !");
                }
                // ---------------------------------------
            }
        }
    }

    public void effet(Personnage joueur){
        joueur.setForce(joueur.getForce() + this.force);
        System.out.println("Vous avez gagné " + this.force + " de force");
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
        + "MUSCULATION\n"
        + "Coûte 2 d'énergie\n"
        + "Gagnez " + this.force + " de force" 
        + "\n========================";
    }
}
