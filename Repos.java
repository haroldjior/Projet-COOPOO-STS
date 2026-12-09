//Bélinda et Marc
public class Repos extends Salle{
    private int soin;


    public Repos(int p_soin){
        super();
        this.soin = p_soin;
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

    }

}