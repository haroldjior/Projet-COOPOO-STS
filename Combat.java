/**
 * Classe fille de salle
 * Permet de gérer le combat entre le joueur et les ennemis
 * Chaque combat est généré aléatoirement selon l'étage du joueur
 * Le joueur sort du combat soit en battant tous les ennemis, soit en perdant tous ses points de vie, soit en abandonnant le combat
 * A la fin du combat, le joueur gagne une récompense en fonction des ennemis battus
 * 
 * @author Nathan MENANTEAU-PION
 * @author Bélinda KUBICKI
 * @author Thomas Mayoral 
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Combat extends Salle {
    private int nbEnnemi;
    private boolean termine = false; // true si le combat est terminé, false sinon
    private List <Personnage> tour ; // liste des personnages présents dans le combat, le joueur et les ennemis
    private Joueur joueur; //joueur qui participe au combat
    private int recompense ;// récompense en pièces que le joueur gagne à la fin du combat
    private boolean victoire = false; // true si le joueur a gagné le combat, false sinon, permet de donner une récompense ou non


    /**
     * Permet de générer un combat aléatoire selon l'étage du joueur
     * Le combat est généré avec un nombre d'ennemis aléatoire, et selon l'étage du joueur, le type d'ennemi est choisi aléatoirement
     * La récompense est calculé en fonction du type d'ennemi et du nombre d'ennemis
     * @author Nathan MENANTEAU-PION
     * @param joueur
     */
    public Combat (Joueur joueur){
        super();
        this.joueur = joueur;
        this.tour = new ArrayList<>();
        this.tour.add(joueur);
        Ennemi.COMMON_COUNTER = 1;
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

    public void setNbEnnemi(int nbEnnemi){
        this.nbEnnemi = nbEnnemi;
    }

    public Joueur getJoueur (){
        return this.joueur;
    }

    public boolean getTermine(){
        return this.termine;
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


    /**
     * Permet de générer un nombre aléatoire d'ennemis pour cette salle
     * @author Nathan MENANTEAU-PION
     * @return un nombre aléatoire d'ennemis entre 1 et 3
     */
    public static int randomNbEnnemi() {
        double r = Math.random();
        int randomNum = (int) (r * (4 - 1)) + 1;
        return randomNum;
    }

    /**
     * Permet de générer un type d'ennemi aléatoire pour cette salle
     * @author Nathan MENANTEAU-PION
     * @return un nombre aléatoire entre 1 et 100
     */
    public static int randomEnnemiType() {
        double r = Math.random();
        int randomNum = (int) (r * (101 - 1)) + 1;
        return randomNum;
    }

    public void setNbEnnemi(){
        this.nbEnnemi = randomNbEnnemi();
    }

    /**
     * Permet d'ajouter un ennemi simple à la liste des personnages présents dans le combat
     * Ajout un nombre d'ennemi simple correspondant à l'attribut NbEnnemi
     * @author Nathan MENANTEAU-PION
     */
    public void ajoutEnnemiSimple(){
        for (int i = 0; i < nbEnnemi ; i++){
            this.tour.add(new EnnemiSimple());
            setRecompense(getRecompense()+30);
        }
    }

    /**
     * Permet d'ajouter un ennemi élite à la liste des personnages présents dans le combat
     * @author Nathan MENANTEAU-PION
     */
    public void ajoutEnnemiElite(){
        this.tour.add(new EnnemiElite());
    }

    /**
     * Permet d'ajouter un ennemi boss à la liste des personnages présents dans le combat
     * @author Nathan MENANTEAU-PION
     */
    public void ajoutEnnemiBoss(){
        this.tour.add(new EnnemiBoss());
    }

    /**
     * Permet de choisir une cible parmi les ennemis présents dans le combat
     * La méthode affiche la liste des ennemis présents dans le combat et demande à l'utilisateur
     * de rentrer l'identifiant de l'ennemi qu'il souhaite attaquer
     * La méthode vérifie que l'identifiant rentré correspond à un ennemi présent dans le combat et retourne l'ennemi correspondant
     * Si l'identifiant rentré ne correspond à aucun ennemi présent dans le combat, la méthode affiche un message d'erreur et redemande à l'utilisateur de rentrer un identifiant valide
     * @param tour étantla liste des personnages présent dans le combat
     * @return l'ennemi choisi par l'utilisateur
     * @author Nathan MENANTEAU-PION
     * @author Bélinda KUBICKI
     * @author Thomas Mayoral
     */
    public static Personnage choixCible(List<Personnage> tour) {
        while (true) {
            for (Personnage perso : tour) {
                if (perso instanceof Ennemi) {
                    Ennemi ennemi = (Ennemi) perso;
                    System.out.println("Pour attaquer l'ennemi  " + ennemi.getVersion() + " rentrez : " + ennemi.getVersion());
                }
            }

            System.out.println("Choisissez un ennemi à attaquer\n");
            int ent = Salle.saisieEntier();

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

    /**
     * Permet de choisir une cible parmi les ennemis présents dans le combat pour les tests unitaires
     * La méthode vérifie que l'identifiant rentré correspond à un ennemi présent dans le combat et retourne l'ennemi correspondant
     * Si l'identifiant rentré ne correspond à aucun ennemi présent dans le combat, la méthode retourne null
     * @author Nathan MENANTEAU-PION
     * @param tour qui est la liste des personnages présent dans la salle
     * @param id qui est l'id de l'ennemi que l'on souhaite attaquer
     * @return l'ennemi choisi par l'utilisateur ou null si l'identifiant ne correspond à aucun ennemi présent dans le combat
     */

    public static Personnage choixCible(List<Personnage> tour, int id) {
        for (Personnage perso : tour) {
            if (perso instanceof Ennemi) {
                Ennemi ennemi = (Ennemi) perso;
                System.out.println("Pour attaquer " + ennemi.getVersion() + " rentrez son identifiant ");
                if (id == ennemi.getVersion()) {
                    return ennemi;
                }
            }
        }
        return null;
    }

    /**
     * Permet de dérouler le combat entre le joueur et les ennemis
     * Le combat se déroule en tour de rôle, le joueur joue en premier, puis les ennemis jouent à tour de rôle
     * Au début du combat il y a un appel pour définir le deck du joueur
     * Le combat se termine lorsque le joueur a perdu tous ses points de vie, ou lorsque tous les ennemis ont été vaincus, ou lorsque le joueur décide d'abandonner le combat
     * A la fin du combat, le joueur récupère les récompenses
     * @author Nathan MENANTEAU-PION
     * @author Bélinda KUBICKI
     */
    public void deroulementCombat() {
        
        System.out.println("----------LE COMBAT COMMENCE----------  !\n");
        int numTour = 0;
        joueur.viderDefausse();
        joueur.viderPioche();
        joueur.setPioche(joueur.getDeck());
        
        while (!termine) {
            numTour++;
            System.out.println("palier " + Salle.palier + "!\n");
            System.out.println("étage " + Salle.etage + "!\n");
            System.out.println("### TOUR " + numTour + " ###\n");
            for (Personnage perso : new ArrayList<>(this.tour)) {
                if (termine) break;
                if (!this.tour.contains(perso)) continue;
                if (perso instanceof Ennemi) {
                    tourEnnemi((Ennemi) perso, getJoueur());
                } else {
                    tourJoueur(getJoueur());
                }
            }
        }
        System.out.println("----------LE COMBAT EST TERMINE !!!!!----------  !\n");
        combatGagne();
        recompense();
    }

    /**
     * Permet de réaliser le tour de l'ennemi
     * En premier l'ennemi efface ses malus sauf affaibli
     * Ensuite il attaque le joueur, si le joueur est tué il peut décider d'abandonner ou de continuer le combat
     * Ensuite l'ennemi charge sa prochaine action et il y a remise a zero si il est affaibli, car affaibli réduit les dégats qu'il peut mettre
     * @param ennemi qui est l'ennemi qui doit jouer
     * @param joueur qui est la cible de l'ennemi pour l'attaque 
     * @author Nathan MENANTEAU-PION
     */
    public void tourEnnemi(Ennemi ennemi, Personnage joueur){
        ennemi.remiseAZero();
        ennemi.attaquer(joueur);  
        if(ennemi.getAction() == Action.ATTAQUE){
            System.out.println("L'ennemi " + ennemi.getVersion() + " attaque le joueur !");
            System.out.println("Le joueur a maintenant " + joueur.getPv() + " PV\n");
        } else if (ennemi.getAction() == Action.DEFENSE){
            System.out.println("L'ennemi " + ennemi.getVersion() + " se défend !");
            System.out.println("L'ennemi " + ennemi.getVersion() + " a maintenant " + ennemi.getBouclier() + " de bouclier\n");
        } else if (ennemi.getAction() == Action.BONUS){
            System.out.println("L'ennemi " + ennemi.getVersion() + " se booste !");
            System.out.println("L'ennemi " + ennemi.getVersion() + " a maintenant " + ennemi.getForce() + " de force\n");
        } else if (ennemi.getAction() == Action.MALUS){
            System.out.println("L'ennemi " + ennemi.getVersion() + " affaiblit le joueur !");
            System.out.println("Le joueur est maintenant affaibli et inflige moins de dégâts !\n");
        }

        checkIfDead();
        ennemi.prochaineAction();
        ennemi.remiseAZeroAffaibli();
    }

    /**
     * Permet de réaliser le tour du joueur 
     * En premier le joueur à une remise à zero des malus mais pas pour affaiblie car il réduit les dégat infligé par le joueur
     * Son énergie est remise à zéro
     * Sa main est mise à jour 
     * Ensuite il y a une boucle jusqu'à que le joueur choisisse de finir son tour
     * Il y a une vérification à chaque fois que le joueur joue une carte pour voir si un ennemi est mort 
     * ensuite il perd les cartes restente dans sa main
     * @param joueur qui rentre dans le combat
     * @author Nathan MENANTEAU-PION
     */
    public void tourJoueur(Joueur joueur){
        joueur.remiseAZero();
        joueur.setEnergie(joueur.getEnergieMax());
        joueur.piocherMain();    
        
        boolean fintour = false;
        while (fintour==false && !termine){

            // Affichage des informations du combat
            for (Personnage p : tour) {
                System.out.println(p.toString());
            }
            System.out.println("# Main du joueur #");

            joueur.afficherMain();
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

    /**
     * Permet de vérifier si le joueur ou un ennemi est mort
     * Si le joueur est mort, il peut choisir d'abandonner ou de continuer le combat
     * Si un ennemi est mort, il est retiré de la liste des personnages présents dans le combat et le nombre d'ennemis est décrémenté
     * Si le joueur a gagné le combat, la méthode combatGagne() est appelée pour mettre à jour l'attribut victoire
     * @author Nathan MENANTEAU-PION
     */
    public void checkIfDead() {
        if (joueur.getPv() <= 0) {
            joueur.setPv(0);
            if (!abandon()) {
                System.out.println("Vous avez été vaincu par les ennemis...");
                this.victoire = false;
                this.termine = true;
                return;
            } else {
                joueur.setPv(joueur.getPvMax());
                System.out.println("Vous avez choisi de continuer le combat avec vos PV restaurés.");
            }
        }

        List<Personnage> copie = new ArrayList<>(this.tour);
        for (Personnage perso : copie) {
            if (perso instanceof Ennemi && perso.getPv() <= 0) {
                System.out.println("L'ennemi " + ((Ennemi) perso).getVersion() + " est mort !");
                this.tour.remove(perso);
                this.nbEnnemi = Math.max(0, this.nbEnnemi - 1);
            }
        }

        if (!aEncoreDesEnnemis()) {
            this.victoire = true;
            this.termine = true;
        }
    }

    /**
     * Permet de vérifier si le joueur ou un ennemi est mort pour les tests unitaires
     * Si le joueur est mort, il récupère tous ses points de vie et le combat continue
     * Si un ennemi est mort, il est retiré de la liste des personnages présents
     * @author Nathan MENANTEAU-PION
     * @author Bélinda KUBICKI
     * @author Thomas Mayoral
     */
    public void checkIfDeadAbandonFalsePourTest() {
        if (joueur.getPv() <= 0) {
            joueur.setPv(joueur.getPvMax());
            System.out.println("Vous avez choisi de continuer le combat avec vos PV restaurés.");
        }

        List<Personnage> copie = new ArrayList<>(this.tour);
        for (Personnage perso : copie) {
            if (perso instanceof Ennemi && perso.getPv() <= 0) {
                System.out.println("L'ennemi " + ((Ennemi) perso).getVersion() + " est mort !");
                this.tour.remove(perso);
                this.nbEnnemi = Math.max(0, this.nbEnnemi - 1);
            }
        }

        if (!aEncoreDesEnnemis()) {
            this.victoire = true;
            this.termine = true;
        }
    }

    /**
     * Permet de vérifier si le joueur a gagné le combat
     * Le joueur gagne le combat si il a encore des points de vie et qu'il n'y a plus d'ennemis vivants
     * @autor Bélinda KUBICKI
     * @author Thomas Mayoral
     */
    public void combatGagne() {
        this.victoire = (joueur.getPv() > 0 && !aEncoreDesEnnemis());
    }

    /**
     * Permet de vérifier si il reste des ennemis vivants dans le combat
     * @return true si il reste des ennemis vivants, false sinon 
     * @author Bélinda KUBICKI
     * @author Thomas Mayoral
     */
    public boolean aEncoreDesEnnemis() {
        for (Personnage perso : this.tour) {
            if (perso instanceof Ennemi && perso.getPv() > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Permet de donner la récompense au joueur à la fin du combat
     * Le joueur gagne de l'argent et peut choisir une carte parmi 2 cartes aléatoires
     * Si le joueur a perdu le combat techniquement il le devrait pas avoir de récompense, mais si le joueur décide de ne pas abandonner alors il gagne qaund même les récompenses
     * @author Nathan MENANTEAU-PION
     */
    public void recompense (){
        if (this.victoire == true){
            List <Carte> listeCartes = new ArrayList<>();
            Carte carteChoisie = new Carte();

            System.err.println("Bravo vous avez battu les monstres de cet étage !\nVous gagnez " + getRecompense() + " pièces d'or !");
            this.joueur.setArgent (this.joueur.getArgent() + this.recompense);
            
            for (int i = 0; i < 3; i++) {
                Random random = new Random();
                int index = random.nextInt(Compendium.getCartes().size());
                listeCartes.add(Compendium.getCartes().get(index));
            }

            Carte selection = carteChoisie.choixCarte(listeCartes, "ajouter à votre deck : ");

            if (selection != null) {
                joueur.ajouterCarteDeck(selection.copier());
                System.out.println("Vous avez choisi la carte:\n " + selection.toString());
            } else {
                System.out.println("Aucune carte sélectionnée.");
            }
        }   
    }

    /**
     * Permet de donner la récompense au joueur à la fin du combat pour les tests unitaires
     * @author Nathan MENANTEAU-PION
     */
     public void recompenseTest() {
        if (this.victoire == true) {
            List<Carte> listeCartes = new ArrayList<>();

            this.joueur.setArgent(this.joueur.getArgent() + this.recompense);

            for (int i = 0; i < 3; i++) {
                Random random = new Random();
                int index = random.nextInt(Compendium.getCartes().size());
                listeCartes.add(Compendium.getCartes().get(index));
            }

            joueur.ajouterCarteDeck(listeCartes.get(0));
        }
    }

    /**
     * Demande au joueur si il veut abandonner, si oui le combat se termine, si non le joueur récupère tous ses points de vie mais passe le combat
     * Il gagnera quand même les récompenses 
     * @author Nathan MENANTEAU-PION
     * @return true si le joueur veut continuer, false si il veut abandonner
     */
    public boolean abandon () {
        while (true){   
            System.err.println("Vous êtes à bout de souffle...Souhaitez vous tout de même continuer ? ");
            System.err.println("Rentrez : 1 pour continuer / 2 pour abandonner ...");
            int ent = Salle.saisieEntier();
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

/**
 * Permet de tester la méthode abandon pour les tests unitaires
 * Le joueur récupère tous ses points de vie et le combat continue
 * Le joueur gagne quand même les récompenses
 * @author Nathan MENANTEAU-PION
 * @return true si le joueur veut continuer
 */
    public boolean testAbandonTrue() {
        while (true){   
            System.err.println("Vous êtes à bout de souffle...Souhaitez vous tout de même continuer ? ");
            System.err.println("Rentrez : 1 pour continuer / 2 pour abandonner ...");
            joueur.setPv(joueur.getPvMax());
            return true;
    }
}

}