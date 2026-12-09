import java.util.ArrayList;
import java.util.List;
import java.util.Scanner; 
import java.util.Random;

public class Combat extends Salle {
    private int nbEnnemi ;
    private boolean termine = false;
    private List <Personnage> tour ;
    private Joueur joueur;
    private int recompense ;
    static  Scanner scanner = new Scanner(System.in);
    private boolean victoire = false;


    public Combat (Joueur joueur){
        super();
        this.joueur = joueur;
        this.tour = new ArrayList<>();
        this.tour.add(joueur);
        if (etage == 10 ) {
            ajoutEnnemiBoss();
            setRecompense(100);
        }else if (etage >= 5){       
            if (randomEnnemiType()<30){
                this.nbEnnemi=randomNbEnnemi();
                ajoutEnnemiSimple();
            }
            else {
                ajoutEnnemiElite();
                setRecompense(60);
            }
        }else{
            this.nbEnnemi=randomNbEnnemi();
            ajoutEnnemiSimple();
         }
        }

    public List<Personnage> getTour(){
        return this.tour;
    }

    public int getNbEnnemi(){
        return this.nbEnnemi;
    }

    public Joueur getJoueur (){
        return this.joueur;
    }

    public boolean getTermine(){
        return this.termine;
    }

    public void estTermine (){
        this.termine = false;
    }

    public int getRecompense(){
        return this.recompense;
    }

    public void setRecompense(int recompense){
        this.recompense = recompense;
    }

    public boolean getVictoire (){
        return this.victoire;
    }

//____________________________________________________________________
//calcule le nombre d'ennemi dans la salle en random

    public static int randomNbEnnemi() {
    double r = Math.random();
    int randomNum = (int) (r * (4 - 1)) + 1;
    return randomNum;
    }

    public static int randomEnnemiType() {
    double r = Math.random();
    int randomNum = (int) (r * (101 - 1)) + 1;
    return randomNum;
    }


    public void setNbEnnemi(){
        this.nbEnnemi = randomNbEnnemi();
    }

//____________________________________________________________________

//type d'ennemi ajouté

    public void ajoutEnnemiSimple(){
        for (int i = 0; i < nbEnnemi ; i++){
            this.tour.add(new EnnemiSimple());
            setRecompense(getRecompense()+30);
        }
    }

    public void ajoutEnnemiElite(){
            this.tour.add(new EnnemiElite());
    }

    public void ajoutEnnemiBoss(){
            this.tour.add(new EnnemiBoss());
    }


//____________________________________________________________________

public static Personnage choixCible(List<Personnage> tour) {

    while (true) {
        for (Personnage perso : tour) {
            if (perso instanceof Ennemi) {
                Ennemi ennemi = (Ennemi) perso;
                System.out.println("Pour attaquer " + ennemi.getVersion() + " rentrez son identifiant ");
            }
        }

        System.out.println("Qui souhaitez vous attaquer : ");
        int ent = scanner.nextInt();

        for (Personnage perso : tour) {
            if (perso instanceof Ennemi) {
                Ennemi ennemi = (Ennemi) perso;
                if (ent == ennemi.getVersion()) {
                    return ennemi;
                }
            }
        }
        System.out.println("Identifiant invalide, réessayez.");
    }
}


public void deroulementCombat() {
    joueur.setPioche(joueur.getDeck());
    while (!termine) {
        for (Personnage perso : new ArrayList<>(this.tour)) {
            if (termine) {
                break;
            }
            if (!this.tour.contains(perso)) {
                continue;
            }
            if (perso instanceof Ennemi) {
                tourEnnemi((Ennemi) perso, getJoueur());
            } else {
                tourJoueur(getJoueur());
            }
        }
    }
    combatGagne();
    recompense();
}

public void tourEnnemi(Ennemi ennemi, Personnage joueur){
    ennemi.remiseAZero();
    ennemi.attaquer(joueur);
    if(ennemi.getAction() == Action.ATTAQUE){
        System.out.println("L'ennemi " + ennemi.getVersion() + " attaque le joueur !");
        System.out.println("Le joueur a maintenant " + joueur.getPv() + " PV.");
    } else if (ennemi.getAction() == Action.DEFENSE){
        System.out.println("L'ennemi " + ennemi.getVersion() + " se défend !");
        System.out.println("L'ennemi " + ennemi.getVersion() + " a maintenant " + ennemi.getBouclier() + " de bouclier.");
    } else if (ennemi.getAction() == Action.BONUS){
        System.out.println("L'ennemi " + ennemi.getVersion() + " se booste !");
        System.out.println("L'ennemi " + ennemi.getVersion() + " a maintenant " + ennemi.getForce() + " de force.");
    } else if (ennemi.getAction() == Action.MALUS){
        System.out.println("L'ennemi " + ennemi.getVersion() + " affaiblit le joueur !");
        System.out.println("Le joueur est maintenant affaibli et subira plus de dégâts.");
    }
    
    checkIfDead();
    ennemi.prochaineAction();
    ennemi.remiseAZeroAffaibli();
}

public void tourJoueur(Joueur joueur){
    joueur.remiseAZero();
    joueur.setEnergie(joueur.getEnergieMax());
    joueur.piocherMain();
    for (Personnage p : tour) {
    if (p instanceof Ennemi) {
        Ennemi e = (Ennemi) p;
        System.out.println("Ennemi " + e.getVersion() + " prévoit : " + e.getAction()
            + " (PV : " + e.getPv() + ")");
    }
}
    boolean fintour = false;
    while (fintour==false){
        Carte carte = joueur.jouerCarte(joueur);
        if (carte==null){
            fintour=true;
        }else{
        carte.effet(tour);
        checkIfDead();
        }
    }
    joueur.defausserMain();
    joueur.remiseAZeroAffaibli();
}

public void checkIfDead() {
<<<<<<< HEAD
    for (Personnage perso : this.tour) {
        if (joueur.getPv() <= 0) {
            if (abandon() == false){
                System.out.println("Vous avez été vaincu par les ennemis...");
                this.termine = true;
                return;
            } else {
                joueur.setPv(joueur.getPvMax());
                System.out.println("Vous avez choisi de continuer le combat avec vos PV restaurés.");
            }
            this.termine = true;
            return;
        } else if (perso instanceof Ennemi && perso.getPv() <= 0) {
            System.out.println("L'ennemi " + ((Ennemi) perso).getVersion() + " est mort !");
            
        }
=======
    if (joueur.getPv() <= 0) {
        this.termine = true;
        return;
>>>>>>> 066989ac1b97491986a0ee71c7e64862164bab1a
    }

    List<Personnage> copie = new ArrayList<>(this.tour);
    for (Personnage perso : copie) {
        if (perso instanceof Ennemi && perso.getPv() <= 0) {
            System.out.println("L'ennemi " + ((Ennemi) perso).getVersion() + " est mort !");
            this.tour.remove(perso);
            this.nbEnnemi--;
        }
    }

    if (this.tour.size() == 1) { 
        this.termine = true;
    }
}

public void combatGagne(){
    if (joueur.getPv() != 0){
        this.victoire = true;
    }
    this.victoire = false;
}


public void recompense (){

    if (this.victoire == true){

        List <Carte> listeCartes = new ArrayList();
        Compendium compendium = new Compendium();
        Carte carteChoisie = new Carte();

        System.err.println("Bravo vous avez battu les monstres de cet étage !\nVous gagnez " + getRecompense() + "pièces d'or !");
        this.joueur.setArgent (this.joueur.getArgent() + this.recompense);
        
        for (int i = 0; i < 2; i++) {
                    Random random = new Random();
                    int index = random.nextInt(compendium.getCartes().size());
                    listeCartes.add(compendium.getCartes().get(index));
                }
        for (int i = 0; i < 2; i++) {
            System.out.println("Carte " + (i + 1) + ": " + listeCartes.get(i).toString());
        }

        Carte selection = carteChoisie.choixCarte(listeCartes, "choisir");

        if (selection != null) {
                joueur.ajouterCarteDeck(selection);
                System.out.println("Vous avez choisi la carte: " + selection.toString());
        } else {
            System.out.println("Aucune carte sélectionnée.");
        }
    }   

}

public boolean abandon () {
    while (true){   
        System.err.println("Vous êtes à bout de souffle...Souhaitez vous tout de même continuer ? ");
        System.err.println("Rentrez : 1 pour continuer / 2 pour abandonner ...");
        int ent = scanner.nextInt();
        if (ent==1){
            joueur.setPv(joueur.getPvMax());
            return true;
        }
        else if(ent == 2){
            return false;
        }
        else {
            System.err.println("Valeur invalide, veuillez resaisir votre choix");
        }
    }

}

}