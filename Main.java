public class Main {
    public static void main(String[] args) {

        // =============================================
        // Création de tout ce qui est nécessaire
        Compendium compendium = new Compendium(); // création du compendium
        System.out.println("Le compendium est créé!" );
        Joueur joueur = new Joueur(); // création du joueur
        // =============================================

        // Début de la partie
        System.out.println("=====================================================");
        System.out.println("**************Début de la partie*********************");
        // affichage du joueur
        System.out.println("Joueur créé avec " + joueur.getPv() + " PV et " + joueur.getEnergie() + " d'énergie.");
        //affichage du deck
        System.out.println("Voici la composition du deck :");
        for (Carte carte  : joueur.getDeck()) {
            System.out.println("\n" + carte.toString());
        }
        System.out.println("");


        // création et lancement du premier combat
        Combat combat = new Combat(joueur); // créez une salle de combat et fait entrer le joueur
        System.out.println("Un combat commence ! Nombre d'ennemis : " + combat.getNbEnnemi() + "\n");
        combat.deroulementCombat();

        // boucle de jeu
        while (Salle.palier != 3 && Salle.etage != 10) {
            Salle salle = new Salle(); 
            salle.choixSalle(joueur);
            if (salle instanceof Combat) {
                ((Combat)salle).deroulementCombat();
            }
            else if (salle instanceof Boutique) {
                ((Boutique)salle).afficherBoutique(joueur);
            }
            else if (salle instanceof Repos){
                ((Repos)salle).gainVie(joueur);
            }
        }
    }
}
