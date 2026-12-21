/**
 * Classe mère de toutes les cartes du jeu
 * Définit tous les attributs nécessaire à toutes les cartes
 * Chaque carte est définit au mininum par son UUID, sont coût en énergie, son type de carte,
 * un booleen cible, et un booleen amelioree
 * Chaque carte peut redéfinir ou non les attributs degats, bouclier, force, dexterite, pioche, defausse selon le type de carte
 * 
 * @author Ilan GUERIZEC (Tout le fichier)
 * 
*/

import java.util.List;
import java.util.UUID;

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

    public Carte(){
        this.id = UUID.randomUUID();
    }

    // Getter
    public UUID getID(){ return this.id; };
    public int getDegats(){ return this.degats; };
    public int getBouclier(){ return this.bouclier; };
    public int getForce(){ return this.force; };
    public int getDexterite(){ return this.dexterite; };
    public int getPioche(){ return this.pioche; };
    public int getDefausse(){ return this.defausse; };
    public int getEnergie(){ return this.energie; };
    public TypeCarte getTypeCarte(){ return this.typeCarte; };
    public boolean getCible(){ return this.cible; };
    public boolean getAmelioree(){ return this.amelioree; };

    // Setter
    public void setDegats(int degats){ this.degats = degats; };
    public void setBouclier(int bouclier){ this.bouclier = bouclier; };
    public void setForce(int force){this.force = force; };
    public void setDexterite(int dexterite){this.dexterite = dexterite; };
    public void setPioche(int pioche){ this.pioche = pioche; };
    public void setDefausse(int defausse){ this.defausse = defausse; };
    public void setEnergie(int energie){this.energie = energie; };

    /**
     * Permet d'améliorer une carte
     * Chaque classe fille redéfinit cette méthode spécifiquement
     */
    public void amelioration(){}

    public Carte copier(){
        try {
            return this.getClass().getDeclaredConstructor().newInstance();
        }
        catch (Exception e){
            return null;
        }
    }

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
        if (listeCarte.size() != 0){
            while (true){
                for (Carte carte : listeCarte) {
                    System.out.println(Integer.toString(listeCarte.indexOf(carte) + 1) + " :\n " + carte.toString() + "\n");
                }
                System.out.println("Selectionnez une carte a " + action + "\n");
                int saisie = Salle.saisieEntier();
                if (saisie > 0 && saisie <= listeCarte.size()){
                    return(listeCarte.get(saisie - 1));
                }
                System.out.println("Aucune carte ne correspond à ce numero");
            }
        }
        else{
            System.out.println("La liste de carte est vide\n");
            return null;
        }
    }

    /**
     * Verison de test de la méthode {@link Carte#choixCarte(List, String)}
     * @param listeCarte la liste de carte parmis laquelle choisir
     * @param action une chaine de caractere qui permet l'affichage
     * @param choix un entier qui permet la simulation de la saisie
     * @return la carte choisit
     */
    public Carte choixCarte(List<Carte> listeCarte, String action, int choix){
        return (listeCarte.get(choix - 1));
    }
}
