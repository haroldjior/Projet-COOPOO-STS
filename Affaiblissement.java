import java.util.List;

/**
 * Affaiblissement est une des cartes disponibles dans les récompenses de cartes
 * Compétence qui coûte 0 et qui applique Affaiblit à 1 ennemi au choix
 * Améliorée : inflige 3 dégâts à l'ennemi choisi
 * 
 * @author Marc BONNIN (tout le fichier)
 * @author Bélinda KUBICKI (que la méthode toString)
*/
public class Affaiblissement extends Carte{
    
    public Affaiblissement(){
        super();
        this.energie = 0;
        this.typeCarte = TypeCarte.COMPETENCE;
        this.cible = true;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     * @author Marc BONNIN
     */
    public void amelioration(){
        this.degats = 3;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Le joueur choisit une cible, qui reçoit Affaiblit.
     * Si la carte est améliorée, inflige aussi des dégâts en prenant en compte
     * la force du joueur, réduits de 25 % si le joueur est affaibli.
     * @see Carte#effet(List)
     * @author Marc BONNIN
     */
    @Override
    public void effet(List<Personnage> personnages){
        Personnage ennemi = Combat.choixCible(personnages);
        appliquer(ennemi, recupereJoueur(personnages));
    }

    // réécriture avec simulation du choix de cible pour les tests
    public void effet(List<Personnage> personnages, int simulChoix){
        appliquer(personnages.get(simulChoix), recupereJoueur(personnages));
    }

    private static Personnage recupereJoueur(List<Personnage> personnages){
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur) {
                return personnage;
            }
        }
        return null;
    }

    private void appliquer(Personnage ennemi, Personnage joueur){
        ennemi.setAffaibli(true);
        System.out.println("Vous avez appliqué affaibli à l'ennemi " + ((Ennemi) ennemi).getVersion() + ".");

        if (this.amelioree){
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
     * @author Marc BONNIN
     * @author Bélinda KUBICKI
     */
    @Override
    public String toString(){
        if (!this.amelioree){
            return "========================\n"
            + "AFFAIBLISSEMENT\n"
            + "Coûte 0 d'énergie\n" 
            + "Appliquez Affaiblit\n"
            + "========================";
        }
        else{
            return "========================\n"
            + "AFFAIBLISSEMENT\n"
            + "Coûte 0 d'énergie\n"
            + "Appliquez Affaiblit\n" 
            + "Infligez " + this.degats + " degats\n"
            + "========================";
        }
    }
}