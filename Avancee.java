/**
 * Avancée est une des cartes disponibles dans les récompenses de cartes
 * Attaque qui coûte 2 et qui inflige 10 dégats à un ennemi et donne 10 de bouclier au joueur
 * Améliorée : inflige 10 dégâts à l'ennemi choisi et donne 15 de bouclier au joueur
 * 
 * @author Marc BONNIN
*/

import java.util.List;

public class Avancee extends Carte{

    public Avancee(){
        super();
        this.degats = 10;
        this.bouclier = 10;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.energie = 2;
    }

    /**
     * Version spécialisée de {@link Carte#amelioration()}
     * @see Carte#amelioration()
     */
    public void amelioration(){
        this.degats = 15;
        this.bouclier = 15;
        this.amelioree = true;
    }

     /**
     * Version spécialisée de {@link Carte#effet(List)}
     * donne le choix de l'ennemi à attaquer et lui inflige les dégats
     * trouve le joueur dans la lite de personnages et lui donne le bouclier
     * @see Combat#choixCible
     * @see Carte#effet(List)
     */
    @Override
    public void effet(List<Personnage> personnages){
        Personnage ennemi = Combat.choixCible(personnages);

        for (Personnage personnage : personnages){
            if (personnage instanceof Joueur){
                ennemi.recoitDegats(this.degats + personnage.getForce());
                personnage.setBouclier(personnage.getBouclier()+this.bouclier+personnage.getDexterite());
                System.out.println("Vous avez infligé " + (this.degats + personnage.getForce()) + "dégâts à l'ennemi " + ((Ennemi)ennemi).getVersion());
                System.out.println("Vous avez gagné " + (this.bouclier + personnage.getDexterite()) + "de bouclier");
            }
        }
    }


    /**
     * Version spécialisée de {@link Carte#effet(List)}
     * réécriture de la méthode sans les saisies pour pouvoir faire les tests unitaires
     */
    public void effet(List<Personnage> personnages, int simulChoix){
        Personnage ennemi = personnages.get(simulChoix);
        for (Personnage personnage : personnages){
            if (personnage instanceof Joueur){
                ennemi.recoitDegats(this.degats);
                personnage.setBouclier(personnage.getBouclier()+this.bouclier+personnage.getDexterite());
                System.out.println("Vous avez infligé " + (this.degats + personnage.getForce()) + "dégâts à l'ennemi " + ((Ennemi)ennemi).getVersion());
                System.out.println("Vous avez gagné " + (this.bouclier + personnage.getDexterite()) + "de bouclier");
            }
        }
    }

    @Override 
    public String toString(){
        return "========================\n"
            +"AVANCEE\n"
            + "Coûte 2 d'énergie\n"
            + "Infligez "+ this.degats+" degats\n"
            + "Gagnez "+this.bouclier+ " de bouclier\n"
            + "========================";
    }    
}