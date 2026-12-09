/**
 * Percée est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 1 et qui fait perdre 1 PV au joueur puis inflige 9 dégâts à TOUS les ennemis
 * Améliorée : 12 dégâts
 * 
 * @author Marc BONNIN
 */
import java.util.List;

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
     * la force du joueur
     * @see Carte#effet(List)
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
        joueur.setPv(joueur.getPv() - 1); // Fait perdre 1 pv au joueur, ignore le bouclier
        
        // Inflige les dégats à tous les ennemis
        for (Personnage ennemi : personnages) {
            if (ennemi instanceof Ennemi){
                ennemi.recoitDegats(this.degats + joueur.getForce());
            }
        }
    }

    @Override
    public String toString(){
        return ("========================\n"+"(1) === Percee ===\nPerdez 1 PV\nInfligez 9 degats a TOUS les ennemis\n========================");
    }
}
