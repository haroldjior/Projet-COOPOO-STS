/**
 * Affaiblissement est une des cartes disponibles dans les récompenses de cartes
 * Compétence qui coûte 1 et qui applique Affaiblit à 1 ennemi au choix
 * Améliorée : inflige 3 dégâts à l'ennemi choisit
 * 
 * @author Marc BONNIN
*/

import java.util.List;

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
     */
    public void amelioration(){
        this.degats = 3;
        this.amelioree = true;
    }

    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * Récupère le joueur dans la liste
     * Lui perdre 1 PV au joueur (passe a travers le bouclier)
     * Puis inflige les dégâts à TOUS les ennemis en prenant en compte
     * la force du joueur
     * @see Carte#effet(List)
     */
    public void effet(List<Personnage> personnages){

        // Récupère le joueur dans la liste
        Personnage joueur = null;
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur) {
                joueur = personnage;
            }
        }

        Personnage ennemi = Combat.choixCible(personnages); // Choix de la cible
        ennemi.setAffaibli(true); // application de Affaiblit
        System.out.println("Vous avez appliqué affaibli à l'ennemi " + ((Ennemi)ennemi).getVersion());
        if (this.amelioree = true){
            ennemi.recoitDegats(this.degats + joueur.getForce());
            System.out.println("Vous avez infligé " + (this.degats + joueur.getForce()) + " dégats à l'ennemi " + ((Ennemi)ennemi).getVersion());
        }
    }

    //réecriture avec simulation du choix de cible pour les tests
    public void effet(List<Personnage> personnages, int simulChoix){

        // Récupère le joueur dans la liste
        Personnage joueur = null;
        for (Personnage personnage : personnages) {
            if (personnage instanceof Joueur) {
                joueur = personnage;
            }
        }

        Personnage ennemi = personnages.get(1); // Choix de la cible
        ennemi.setAffaibli(true); // application de Affaiblit
        System.out.println("Vous avez appliqué affaibli à l'ennemi " + ((Ennemi)ennemi).getVersion());
        if (this.amelioree = true){
            ennemi.recoitDegats(this.degats + joueur.getForce());
            System.out.println("Vous avez infligé " + (this.degats + joueur.getForce()) + " dégats à l'ennemi " + ((Ennemi)ennemi).getVersion());
        }
    }

    @Override
    public String toString(){
        if (this.amelioree = false){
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
            + "Infligez " + this.degats + "degats\n"
            + "========================";
        }
    }
}

