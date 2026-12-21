//Ilan
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class BlindageTest {

    Carte blindage = new Blindage();
    Carte blindage2 = new Blindage();
    Personnage joueur = new Joueur();
    Personnage joueur2 = new Joueur();

    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(2, blindage.getEnergie());
        assertEquals(2, blindage.getDexterite());
        assertFalse(blindage.getAmelioree());

        // avec amélioration
        ((Blindage)blindage).amelioration();
        assertEquals(3, blindage.getDexterite());
        assertTrue(blindage.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans dexterite
        ((Blindage)blindage).effet(joueur);
        assertEquals(2, joueur.getDexterite());

        ((Blindage)blindage).amelioration();
        ((Blindage)blindage).effet(joueur);
        assertEquals(5, joueur.getDexterite());

        // Test avec 2 de dexterite
        joueur2.setDexterite(2);
        ((Blindage)blindage2).effet(joueur2);
        assertEquals(4, joueur2.getDexterite()); // force = 2 + 2 = 4

        ((Blindage)blindage2).amelioration();
        ((Blindage)blindage2).effet(joueur2);
        assertEquals(7, joueur2.getDexterite()); // force = 4 + 3 = 7
    }
}
