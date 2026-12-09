/**
 * Classe mère de toutes les salles du jeu
 * Comprend les salles : Combat, Boutique et Repos
 * 
 * @author Ilan GUERIZEC & Thomas Mayoral
 */

import java.util.Scanner;

public class Salle {
    protected  int palier;
    protected int etage;
    private Scanner scanner = new Scanner(System.in);

    public Salle(){
        this.palier = 1;
        this.etage = 1;
    }

    public int getPalier(){
        return this.palier;
    }

    public int getEtage() {
        return this.etage;
    }

    public void setPalier(int palier) {
        this.palier = palier;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

    /**
     * Affiche un menu pour la selection de la prochaine Salle
     * @param joueur le joueur
     * @return une nouvelle instance de la salle choisit
     */
    public Salle choixSalle(Joueur joueur){

        while (true) {
            System.out.println("Prochaine salle : ");
            System.out.println("1 : Combat");
            System.out.println("2 : Boutique");
            System.out.println("3 : Repos");
            System.out.println("");
            System.out.print("Votre choix : ");

            int choix = scanner.nextInt();

            if (choix == 1 || choix == 2 || choix == 3) {
                
                switch (choix) {
                    case 1:
                        Salle combat = new Combat(joueur);
                        return combat;
                    case 2:
                        Salle boutique = new Boutique();
                        return boutique;
                    case 3:
                        Salle repos = new Repos();
                        return repos;
                    default:
                        return null;
                }
            }
            System.out.println("Choix invalide !");
        }
    }
}