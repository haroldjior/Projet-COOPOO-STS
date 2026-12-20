/**
 * Classe mère de toutes les salles du jeu
 * Comprend les salles : Combat, Boutique et Repos
 * 
 * @author Ilan GUERIZEC & Thomas Mayoral
 */

import java.util.Scanner;

public class Salle {
    protected static int palier = 0;
    protected static int etage = 0;
    private static Scanner scanner = new Scanner(System.in);

    public Salle(){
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

    public static int saisieEntier(String message){
        while (true) {
            System.out.print(message);
            String saisie = scanner.nextLine().trim();
            try {
                return Integer.parseInt(saisie);
            }
            catch (NumberFormatException e){
                System.out.println("Saisie invalide, entrer un nombre entier");
            }
        }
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
                            setEtage(Salle.etage + 1);
                            Salle combat = new Combat(joueur);
                            return combat;
                        case 2:
                            setEtage(Salle.etage + 1);
                            Salle boutique = new Boutique();
                            return boutique;
                        case 3:
                            setEtage(Salle.etage + 1);
                            Salle repos = new Repos();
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