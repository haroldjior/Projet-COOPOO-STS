/**
 * Classe mère de toutes les salles du jeu
 * Comprend les salles : Combat, Boutique et Repos
 * 
 * @author Ilan GUERIZEC & Thomas Mayoral
 */

import java.util.Scanner;

public class Salle {
    protected static int palier;
    protected static int etage;
    private Scanner scanner = new Scanner(System.in);

    public Salle(){
        palier = 0;
        etage = 0;
    }

    public int getPalier(){
        return palier;
    }

    public int getEtage() {
        return etage;
    }

    public void setPalier(int p_palier) {
        palier = p_palier;
    }

    public void setEtage(int p_etage) {
        etage = p_etage;
    }

    /**
     * Affiche un menu pour la selection de la prochaine Salle
     * @param joueur le joueur
     * @return une nouvelle instance de la salle choisit
     */
    public Salle choixSalle(Joueur joueur){

        while (true) {
            if (Salle.etage == 10) {
                System.out.println("C'est l'heure du boss !");
                Salle combat = new Combat(joueur);
                setEtage(1);
                setPalier(Salle.palier + 1);
                return combat;
            }
            else{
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
                            setEtage(Salle.etage + 1);
                            return combat;
                        case 2:
                            Salle boutique = new Boutique();
                            setEtage(Salle.etage + 1);
                            return boutique;
                        case 3:
                            Salle repos = new Repos();
                            setEtage(Salle.etage + 1);
                            return repos;
                        default:
                            return null;
                    }
                }
            }
            System.out.println("Choix invalide !");
        }
    }
}