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
        System.out.println("palier " + Salle.palier + "!\n");
        System.out.println("étage " + Salle.etage + "!\n");
        if (joueur.pvMax > joueur.pv+this.soin){
            joueur.pv = joueur.pv+this.soin;
            System.out.println("Vous avez récupéré " + this.soin + " PV. Votre vie actuelle est de " + joueur.pv + " PV.");
        }
        else{
            int pvRecuperes = joueur.getPvMax() - joueur.getPv();
            joueur.pv = joueur.pvMax;
            System.out.println("Vous avez récupéré " + pvRecuperes + " PV. Votre vie actuelle est de " + joueur.pv + " PV.");
        }
    }

}