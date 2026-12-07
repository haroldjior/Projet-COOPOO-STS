/**
 * Classe mère de toutes les cartes du jeu
 * Définit tous les attributs nécessaire à toutes les cartes
 * Chaque carte est définit au mininum par son UUID, sont coût en énergie, son type de carte,
 * un booleen cible, et un booleen amelioree
 * Chaque carte peut redéfinir ou non les attributs degats, bouclier, force, dexterite, pioche, defausse selon le type de carte
 * 
 * @author Ilan GUERIZEC
 * 
*/

import java.util.List;
import java.util.UUID;
import java.util.Scanner;

public class Carte {
    private final UUID id;
    protected int degats = 0;
    protected int bouclier = 0;
    protected int force = 0; // la valeur de force que la carte donne au joueur
    protected int dexterite = 0; // la valeur de dexterite que la carte donne au joueur
    protected int pioche = 0; // le nombre de carte que la carte fait piocher
    protected int defausse = 0; // le nombre de carte que la carte fait défausser
    protected int energie = 1;
    protected TypeCarte typeCarte;
    protected boolean cible; // true si la carte nécessite une cible, false sinon
    protected boolean amelioree = false; // true si la carte est amelioree, false sinon
    Scanner scanner = new Scanner(System.in);

    public Carte(){
        this.id = UUID.randomUUID();
    }

    public UUID getID(){ return this.id; };
    public int getDegats(){ return this.degats; };
    public void setDegats(int degats){ this.degats = degats; };
    public int getBouclier(){ return this.bouclier; };
    public void setBouclier(int bouclier){ this.bouclier = bouclier; };
    public int getForce(){ return this.force; };
    public void setForce(int force){this.force = force; };
    public int getDexterite(){ return this.dexterite; };
    public void setDexterite(int dexterite){this.dexterite = dexterite; };
    public int getPioche(){ return this.pioche; };
    public void setPioche(int pioche){ this.pioche = pioche; };
    public int getDefausse(){ return this.defausse; };
    public void setDefausse(int defausse){ this.defausse = defausse; };
    public int getEnergie(){ return this.energie; };
    public void setEnergie(int energie){this.energie = energie; };
    public TypeCarte getTypeCarte(){ return this.typeCarte; };
    public boolean getCible(){ return this.cible; };
    public boolean getAmelioree(){ return this.amelioree; };

    /**
     * Permet d'améliorer une carte
     * Chaque classe fille redéfinit cette méthode spécifiquement
     */
    public void amelioration(){}

    /**
     * Applique l'effet de la carte sur un ou plusieurs personnages selon la carte
     * Chaque classe fille redéfinit cette méthode spécifiquement
     * @param personnages liste des personnages présent dans le combat
     */
    public void effet(List<Personnage> personnages){}

    /**
     * Permet de demander au joueur une carte parmis une liste de carte,
     * la liste peut etre sa main, sa pioche, sa defausse ou autre
     * @param listeCarte la liste de carte parmis laquelle choisir
     * @param action une chaine de caractère qui permet l'affichage
     * @return la carte choisit parmis la liste
     */
    public Carte choixCarte(List<Carte> listeCarte, String action){

        while (true){
            for (Carte carte : listeCarte) {
                System.out.println(Integer.toString(listeCarte.indexOf(carte) + 1) + " : " + carte.toString());
                System.out.println();
            }
            System.out.println("Selectionnez une carte a " + action + " :");
            int saisie = scanner.nextInt();
            if (saisie - 1 <= listeCarte.size()){
                return(listeCarte.get(saisie - 1));
            }
            System.out.println("Aucune carte ne correspond à ce numero");
        }
    }
}
