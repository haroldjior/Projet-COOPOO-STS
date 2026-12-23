import java.util.List;

/**
 * Percée est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 1 et qui fait perdre 1 PV au joueur puis inflige 9 dégâts à TOUS les ennemis
 * Améliorée : 12 dégâts
 * 
 * @author Marc BONNIN
 * @author Bélinda KUBICKI (que la méthode toString)
 */
public class Percee extends Carte {
    
    public Percee(){
        super();
        this.degats = 9;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.cible = false;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     * @author Marc BONNIN
     */
    public void amelioration(){
        this.degats = 12;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Fait perdre 1 PV au joueur (passe a travers le bouclier)
     * Puis inflige les dégâts à TOUS les ennemis en prenant en compte
     * la force du joueur, réduits de 25 % si le joueur est affaibli
     * @see Carte#effet(List)
     * @author Marc BONNIN
     */
    @Override
    public void effet(List<Personnage> personnages){
        
        // Récupère le joueur dans la liste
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

        joueur.setPv(joueur.getPv() - 1); // Fait perdre 1 pv au joueur, ignore le bouclier
        System.out.println("Vous avez perdu 1 PV.");

        // Calcul des dégâts en prenant en compte la force et l'affaiblissement
        int degatsInfliges = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsInfliges = (int) Math.round(degatsInfliges * 0.75);
        }

        // Inflige les dégats à tous les ennemis
        for (Personnage ennemi : personnages) {
            if (ennemi instanceof Ennemi){
                ennemi.recoitDegats(degatsInfliges);
            }
        }
        System.out.println("Vous avez infligé " + degatsInfliges + " dégâts à TOUS les ennemis.");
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
        + "PERCEE\n"
        + "Coûte 1 d'énergie\n"
        + "Perdez 1 PV\n"
        + "Infligez " + this.degats + " degats a TOUS les ennemis\n"
        + "========================";
    }
}