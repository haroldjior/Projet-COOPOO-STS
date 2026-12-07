import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class DefenseTest {
    
    Carte defense = new Defense();
    Carte defense2 = new Defense();
    Personnage joueur = new Joueur(20, 20, 0, 0, 0, 0, 0, 0);
    Personnage joueur2 = new Joueur(20, 20, 0, 0, 2, 0, 0, 0);

    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(5, defense.getBouclier());
        assertFalse(defense.getAmelioree());

        // avec amelioration
        ((Defense)defense).amelioration();
        assertEquals(8, defense.getBouclier());
        assertTrue(defense.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans dexterité
        assertEquals(0, joueur.getBouclier());
        ((Defense)defense).effet(joueur); // défense => 5
        assertEquals(5, joueur.getBouclier()); // bouclier = 5

        ((Defense)defense).amelioration(); // défense => 8
        ((Defense)defense).effet(joueur);
        assertEquals(13, joueur.getBouclier()); // bouclier = 5 + 8

        // Test avec 2 de dexterité
        assertEquals(0, joueur2.getBouclier());
        ((Defense)defense2).effet(joueur2); // défense => 5 + 2 dexté
        assertEquals(7, joueur2.getBouclier()); // bouclier = 7

        ((Defense)defense2).amelioration(); // défense => 8 + 2 dexté
        ((Defense)defense2).effet(joueur2);
        assertEquals(17, joueur2.getBouclier()); // bouclier = (5+2) + (8+2) = 17
    }
}
