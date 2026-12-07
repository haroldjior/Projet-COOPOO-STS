// Ilan

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MusculationTest {
    
    Carte musculation = new Musculation();
    Carte musculation2 = new Musculation();
    Personnage joueur = new Joueur(20, 20, 0, 0, 0, 0, 0, 0);
    Personnage joueur2 = new Joueur(20, 20, 0, 2, 0, 0, 0, 0);

    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(2, musculation.getEnergie());
        assertEquals(2, musculation.getForce());
        assertFalse(musculation.getAmelioree());

        // avec amélioration
        ((Musculation)musculation).amelioration();
        assertEquals(3, musculation.getForce());
        assertTrue(musculation.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans force
        ((Musculation)musculation).effet(joueur);
        assertEquals(2, joueur.getForce());

        ((Musculation)musculation).amelioration();
        ((Musculation)musculation).effet(joueur);
        assertEquals(5, joueur.getForce());

        // Test avec 2 de force
        ((Musculation)musculation2).effet(joueur2);
        assertEquals(4, joueur2.getForce()); // force = 2 + 2 = 4

        ((Musculation)musculation2).amelioration();
        ((Musculation)musculation2).effet(joueur2);
        assertEquals(7, joueur2.getForce()); // force = 4 + 3 = 7

    }
}
