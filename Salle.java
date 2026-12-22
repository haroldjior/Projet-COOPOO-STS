import java.util.Scanner;

/**
 * Classe mère de toutes les salles du jeu
 * Comprend les salles : Combat, Boutique et Repos
 * 
 * @author Ilan GUERIZEC
 * @auhtor Thomas MAYORAL
 * @author Nathan MENANTEAU-PION
 */
public class Salle {
    protected static int palier = 1;
    protected static int etage = 1;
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

    /**
     * Permet la saisie sécurisée d'un entier
     * @return l'entier choisit
     * @author Ilan GUERIZEC
     */
    public static int saisieEntier(){
        while (true) {
            System.out.print("Votre choix :");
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
     * @author Ilan GUERIZEC
     */
    public Salle choixSalle(Joueur joueur){

        while (true) {
            if (Salle.etage == 9) {
                System.out.println("C'est l'heure du boss !");
                setEtage(10);
                Salle combat = new Combat(joueur);
                return combat;
            }
            else{
                System.out.println("Prochaine salle : ");
                System.out.println("1 : Combat");
                System.out.println("2 : Boutique");
                System.out.println("3 : Repos\n");

                int choix = saisieEntier();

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
            System.out.println("Choix invalide ! Veuillez entrer un entier entre 1 et 3\n");
        }
    }
}