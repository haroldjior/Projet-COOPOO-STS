import java.util.List;

/**
 * Vulnerabilité est une des cartes disponibles dans les récompenses de cartes
 * Compétence qui applique Vulnérable à 1 ennemi au choix
 * Améliorée : donne 3 de bouclier au joueur
 * 
 * @author MARC BONNIN
 * @author Bélinda KUBICKI(que la méthode toString)
*/
public class Vulnerabilite extends Carte {
    
    public Vulnerabilite(){
        super();
        this.energie = 0;
        this.typeCarte = TypeCarte.COMPETENCE;
        this.cible = true;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.bouclier = 3;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Choisit une cible et lui applique vulnérable
     * Si améliorée : applique le bouclier au joueur en prenant
     * en compte la dextérité du joueur
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        
        // Récupère le joueur dans la liste
        Personnage joueur = null;
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur) {
                joueur = personnage;
            }
        }

        Personnage ennemi = Combat.choixCible(personnages); // Choix de la cible
        ennemi.setVulnerable(true); // application de Vulnérable
        System.out.println("Vous avez appliqué vulnérable à l'ennemi " + ((Ennemi)ennemi).getVersion());

        if (this.amelioree == true){
            joueur.setBouclier(joueur.getBouclier() + this.bouclier + joueur.getDexterite());
            System.out.println("Vous avez gagné " + (this.bouclier + joueur.getDexterite()) + " de bouclier");
        }
    }

    public void effet(Personnage joueur, Personnage ennemi){
        ennemi.setVulnerable(true); // application de Vulnérable
        System.out.println("Vous avez appliqué vulnérable à l'ennemi " + ((Ennemi)ennemi).getVersion());
        if (this.amelioree == true){
            joueur.setBouclier(joueur.getBouclier() + this.bouclier + joueur.getDexterite());
            System.out.println("Vous avez gagné " + (this.bouclier + joueur.getDexterite()) + " de bouclier");
        }
    }
    /**    
     * redifinition de toString pour afficher les informations de la carte
     * @author Marc BONNIN
     * @author Bélinda KUBICKI
     */
    @Override
    public String toString(){
        if (this.amelioree == false){
            return "========================\n"
            + "VULNERABILITÉ\n"
            + "Coûte 0 d'énergie\n"
            + "Appliquez Vulnérable à un ennemi\n"
            + "========================";
        }
        else{
            return "========================\n"
            + "VULNERABILITÉ\n"
            + "Coûte 0 d'énergie\n"
            + "Appliquez Vulnérable à un ennemi\n"
            + "Gagnez "+ this.bouclier + " de bouclier\n"
            + "========================";
        }
    }
}
