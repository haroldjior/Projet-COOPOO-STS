public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("**************Début de la partie*********************");
        System.out.println();

        Compendium compendium = new Compendium();
        System.out.println("Le compendium est créé!" );
        System.out.println();

        // création du joueur 
        Joueur joueur = new Joueur();
        System.out.println("Joueur créé avec " + joueur.getPv() + " PV et " + joueur.getEnergie() + " d'énergie.");
        System.out.println();
        
        Boutique boutique = new Boutique();
        boutique.afficherBoutique(joueur);
    }
}
