//Bélinda et Marc
public class Repos extends Salle{

    public Repos(){
        super();
    }

    public void seReposer(Joueur joueur) {
        if(joueur.getPv() >= 60){
            joueur.setPv(joueur.getPvMax());
        }
        else{
            joueur.setPv(joueur.getPv() + 20);
        }
    }
}