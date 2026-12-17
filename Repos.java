//Bélinda et Marc
public class Repos extends Salle{
    private int soin;

    public Repos(){
        super();
        this.soin = 20;
    }

    public int getSoin(){
        return soin;
    }

    public void setSoin(int p_soin){
        this.soin = p_soin;
    }

    public void gainVie(Joueur joueur) {
        if (joueur.pvMax > joueur.pv+this.soin){
            joueur.pv = joueur.pv+this.soin;
        }
        else{
            joueur.pv = joueur.pvMax;
        }
        System.out.println("palier " + Salle.palier + "!\n");
        System.out.println("étage " + Salle.etage + "!\n");
        System.out.println("Vous avez récupéré " + this.soin + " PV. Votre vie actuelle est de " + joueur.pv + " PV.");
    }

}