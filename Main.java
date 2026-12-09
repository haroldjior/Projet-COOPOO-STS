public class Main {
    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("**************Début de la partie*********************");

        // création du compendium
        Compendium compendium = new Compendium();
        System.out.println("Le compendium est créé!" );


        // création du joueur 
        Joueur joueur = new Joueur();
        System.out.println("Joueur créé avec " + joueur.getPv() + " PV et " + joueur.getEnergie() + " d'énergie.");

        //affichage du deck
        System.out.println("Voici la composition du deck :");
        for (Carte carte  : joueur.getDeck()) {
            System.out.println("Carte : \n" + carte.toString());
        }
        

        // création et lancement d'un premier combat
        Combat combat = new Combat(joueur); // créez une salle de combat et fait entrer le joueur
        System.out.println("Un combat commence ! Nombre d'ennemis : " + combat.getNbEnnemi());

        //creationde de la main du joueur avec 5 cartes
         


        // boucle de jeu (tant que le combat n'est pas fini et que le joueur a des PV)
        while (!combat.getTermine() && joueur.getPv() > 0) { // s'execute tant que c'est différent de Termine
            combat.deroulementCombat();
        }

        //appelle la boutique apres le combat
        System.out.println("=======================================================");
        Salle salle = new Salle();
        salle = salle.choixSalle(joueur);
        if(salle instanceof Boutique){
            Boutique boutique = (Boutique) salle;
            boutique.afficherBoutique(joueur);
        }else if(salle instanceof Repos){
            Repos repos = (Repos) salle;
            repos.gainVie(joueur);
        }else if(salle instanceof Combat){
            Combat combat2 = (Combat) salle;
            combat2.deroulementCombat();
        }

    }
}
