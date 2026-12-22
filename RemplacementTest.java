// Ilan GUERIZEC

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class RemplacementTest {
    
    Carte remplacement = new Remplacement();
    Personnage joueur = new Joueur();
    Personnage ennemi = new Ennemi(90, 2);
    
    @Test
    void testAmelioration() {
        // sans ameliorations
        assertEquals(1, remplacement.getPioche());
        assertEquals(1, remplacement.getDefausse());

        // avec amelioration
        remplacement.amelioration();
        assertEquals(2, remplacement.getPioche());
        assertEquals(1, remplacement.getDefausse());
        assertTrue(remplacement.getAmelioree());
    }

    @Test
    void testEffet() {

        // Setup du test
        // ======================================================
        // création de la liste de personnages
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);

        // Création de la pioche du joueur à partir de son deck
        for (Carte carte  : ((Joueur)joueur).getDeck()) {
            ((Joueur)joueur).getPioche().add(carte);
        }
        
        // le joueur pioche sa main
        ((Joueur)joueur).piocherMain();
        // =========================================================


        // Test réel
        // ---------------------------------------------------------
        
        // Sans amélioration

        // récupération de la main du joueur avant d'avoir joué la carte
        List<Carte> main1 = ((Joueur)joueur).getMain();
        assertEquals(5, main1.size());

        // on joue la carte et on defausse la 2e carte de la main (indice 1)
        ((Remplacement)remplacement).effet(personnages, 1);

        // récupération de la main du joueur après avoir joué la carte
        List<Carte> main2 = ((Joueur)joueur).getMain();

        // 1 carte pioché et 1 carte défaussée donc la main reste à 5 cartes
        assertEquals(5, main2.size());
        

        // Avec amélioration

        //amélioration de la carte
        remplacement.amelioration();

        // récupération de la main du joueur avant d'avoir joué la carte
        main1 = ((Joueur)joueur).getMain();
        assertEquals(5, main1.size());

        // on joue la carte et on defausse la 2e carte de la main (indice 1)
        ((Remplacement)remplacement).effet(personnages, 1);

        // récupération de la main du joueur après avoir joué la carte
        main2 = ((Joueur)joueur).getMain();

        // 2 cartes piochées et 1 carte défaussée donc la main passe à 6 cartes
        assertEquals(6, main2.size());

    }
}
