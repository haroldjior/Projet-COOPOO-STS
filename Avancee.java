import java.util.List;

/**
 * Avancée est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 2 et qui inflige 10 dégâts à un ennemi et donne 10 de bouclier au joueur
 * Améliorée : inflige 15 dégâts à l'ennemi choisi et donne 15 de bouclier au joueur
 * 
 * @author Marc BONNIN (tout le fichier)
 * @author Bélinda KUBICKI (que la méthode toString)
*/
public class Avancee extends Carte{

    public Avancee(){
        super();
        this.degats = 10;
        this.bouclier = 10;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.energie = 2;
        this.cible = true;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     * @author Marc BONNIN
     */
    public void amelioration(){
        this.degats = 15;
        this.bouclier = 15;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Donne le choix de l'ennemi à attaquer et lui inflige les dégâts
     * (force du joueur incluse, réduits de 25 % si le joueur est affaibli).
     * Trouve le joueur dans la liste de personnages et lui donne le bouclier
     * @see Combat#choixCible
     * @see Carte#effet(List)
     * @author Marc BONNIN
     */
    @Override
    public void effet(List<Personnage> personnages){
        Personnage ennemi = Combat.choixCible(personnages);
        appliquer(ennemi, recupereJoueur(personnages));
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Réécriture de la méthode sans les saisies pour pouvoir faire les tests unitaires
     * @author Marc BONNIN
     */
    public void effet(List<Personnage> personnages, int simulChoix){
        appliquer(personnages.get(simulChoix), recupereJoueur(personnages));
    }

    private static Personnage recupereJoueur(List<Personnage> personnages){
        for (Personnage personnage : personnages){
            if (personnage instanceof Joueur){
                return personnage;
            }
        }
        return null;
    }

    private void appliquer(Personnage ennemi, Personnage joueur){
        int degatsInfliges = this.degats + joueur.getForce();
        if (joueur.getAffaibli()){
            degatsInfliges = (int) Math.round(degatsInfliges * 0.75);
        }
        int bouclierGagne = this.bouclier + joueur.getDexterite();

        ennemi.recoitDegats(degatsInfliges);
        joueur.setBouclier(joueur.getBouclier() + bouclierGagne);

        System.out.println("Vous avez infligé " + degatsInfliges + " dégâts à l'ennemi "
            + ((Ennemi) ennemi).getVersion() + ".");
        System.out.println("Vous avez gagné " + bouclierGagne + " de bouclier.");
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
            + "AVANCEE\n"
            + "Coûte 2 d'énergie\n"
            + "Infligez " + this.degats + " degats\n"
            + "Gagnez " + this.bouclier + " de bouclier\n"
            + "========================";
    }    
}