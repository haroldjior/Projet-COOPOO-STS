import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ProtectionTest {

    Carte protection = new Protection();
    Carte protection2 = new Protection();
    Personnage joueur = new Joueur(20, 20, 0, 0, 0, 0, 0, 0);
    Personnage joueur2 = new Joueur(20, 20, 0, 0, 2, 0, 0, 0);

    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(5, protection.getBouclier());
        assertFalse(protection.getAmelioree());

        // avec amelioration
        ((Protection)protection).amelioration();
        assertEquals(8, protection.getBouclier());
        assertTrue(protection.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans dexterité
        assertEquals(0, joueur.getBouclier());
        ((Protection)protection).effet(joueur); // défense => 3
        assertEquals(3, joueur.getBouclier()); // bouclier = 3

        ((Protection)protection).amelioration(); // défense => 5
        ((Protection)protection).effet(joueur);
        assertEquals(8, joueur.getBouclier()); // bouclier = 3 + 5 = 8

        // Test avec 2 de dexterité
        assertEquals(0, joueur2.getBouclier());
        ((Protection)protection2).effet(joueur2); // défense => 3 + 2 dexté
        assertEquals(5, joueur2.getBouclier()); // bouclier = 5

        ((Protection)protection2).amelioration(); // défense => 5 + 2 dexté
        ((Protection)protection2).effet(joueur2);
        assertEquals(12, joueur2.getBouclier()); // bouclier = (3+2) + (5+2) = 12
    }
}
