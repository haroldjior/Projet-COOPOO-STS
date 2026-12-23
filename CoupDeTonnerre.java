import java.util.List;

/**
 * Coup de Tonnerre est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 1 et qui inflige 4 dégâts et applique Vulnérable à TOUS les ennemis
 * Améliorée : 8 dégâts
 * 
 * @author Marc BONNIN
 * @author Bélinda KUBICKI (que la méthode toString)
 */
public class CoupDeTonnerre extends Carte {
    
    public CoupDeTonnerre(){
        super();
        this.degats = 4;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.cible = false;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     * @author Marc BONNIN
     */
    public void amelioration(){
        this.degats = 8;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Inflige les dégâts à tous les ennemis en prenant en compte la force du joueur,
     * réduits de 25 % si le joueur est affaibli
     * Puis applique Vulnérable à tous les ennemis
     * @see Carte#effet(List)
     * @author Marc BONNIN
     */
    @Override 
    public void effet(List<Personnage> personnages){
        Personnage joueur = null;
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur) {
                joueur = personnage;
                break;
            }
        }
        if (joueur == null){
            return;
        }

        int degatsInfliges = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsInfliges = (int) Math.round(degatsInfliges * 0.75);
        }

        for (Personnage ennemi : personnages) {
            if (ennemi instanceof Ennemi){
                ennemi.recoitDegats(degatsInfliges);
                ennemi.setVulnerable(true);
            }
        }

        System.out.println("Vous avez infligé " + degatsInfliges + " dégâts à TOUS les ennemis.");
        System.out.println("Vous avez appliqué vulnérable à TOUS les ennemis.");
    }

    /** 
     * redifinition de toString pour afficher les informations de la carte
     * @see java.lang.Object#toString()
     * @author Marc BONNIN
     * @author Bélinda KUBICKI
     */
    @Override
    public String toString(){
        return "========================\n"
        + "COUP DE TONNERRE\n"
        + "Coûte 1 d'énergie\n"
        + "Infligez " + this.degats + " degats\n"
        + "Appliquez Vulnerable à TOUS les ennemis\n"
        + "========================";
    }
}