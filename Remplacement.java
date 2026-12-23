import java.util.List;

/**
 * Remplacement est une des cartes disponibles dans les récompenses de cartes
 * Compétence qui coûte 1 et qui permet au joueur de piocher 1 carte et défausser 1 carte de sa main
 * Améliorée : pioche 2 cartes
 * 
 * @author Ilan GUERIZEC (Tout le fichier)
 * @author Bélinda KUBICKI (que pour toString)
 */
public class Remplacement extends Carte{
    
    public Remplacement(){
        super();
        this.typeCarte = TypeCarte.COMPETENCE;
        this.cible = false;
        this.pioche = 1;
        this.defausse = 1;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.pioche = 2;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Le fait piocher 1 ou 2 fois selon si la carte est améliorée ou pas
     * Le fait se défausser d'une de cartes de sa main selon son choix
     * @see Carte#effet(List)
     */
    @Override 
    public void effet(List<Personnage> personnages){
        for (Personnage personnage : personnages) {
            if(personnage instanceof Joueur){
                if (this.amelioree == true){
                    ((Joueur)personnage).piocher();
                }
                ((Joueur)personnage).piocher();
                Carte carte = choixCarte(((Joueur)personnage).getMain(), "defausser");
                ((Joueur)personnage).defausserCarte(carte);
            }
        }
    }
    
    public void effet(List<Personnage> personnages, int choixCarte){
       for (Personnage personnage : personnages) {
            if(personnage instanceof Joueur){
                if (this.amelioree == true){
                    ((Joueur)personnage).piocher();
                }
                ((Joueur)personnage).piocher();
                ((Joueur)personnage).defausserCarte(((Joueur)personnage).getMain().get(1));
            }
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
        + "REMPIACEMENT\n"
        + "Coûte 1 d'énergie\n"
        + "Piochez" + this.pioche + " carte(s) puis defaussez " + this.defausse + " carte(s) de votre main au choix\n"
        + "========================";
    }
}
