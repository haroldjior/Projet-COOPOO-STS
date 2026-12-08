//Marc BONNIN

import java.util.List;

public class Avancee extends Carte{

    public Avancee(){
        super();
        this.degats = 10;
        this.bouclier = 10;
        this.typeCarte = TypeCarte.ATTAQUE;
        this.energie = 2;
    }

    public void amelioration(){
        this.degats = 15;
        this.bouclier = 15;
        this.amelioree = true;
    }

    @Override
    public void effet(List<Personnage> personnages){
        Personnage ennemi = Combat.choixCible(personnages);
        ennemi.recoitDegats(this.degats);
        for (Personnage personnage : personnages){
            if (personnage instanceof Joueur){
                personnage.setBouclier(personnage.getBouclier()+this.bouclier+personnage.getDexterite());
            }
        }
    }


    //réécriture de la méthode pour les tests sans le chois de cible
    public void effet(List<Personnage> personnages, int simulChoix){
        Personnage ennemi = personnages.get(simulChoix);
        ennemi.recoitDegats(this.degats);
        for (Personnage personnage : personnages){
            if (personnage instanceof Joueur){
                personnage.setBouclier(personnage.getBouclier()+this.bouclier+personnage.getDexterite());
            }
        }
    }

    @Override 
    public String toString(){
        return ("(2) === Avancee ===\nInfligez "+ this.degats+" degats\nGagnez "+this.bouclier+ " de bouclier");
    }


    
}