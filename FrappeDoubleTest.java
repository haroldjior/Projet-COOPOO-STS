import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class FrappeDoubleTest {

    Carte frappeDouble = new FrappeDouble();
    Carte frappeDouble2 = new FrappeDouble();
    Personnage ennemi = new Ennemi(100, 0);
    Personnage joueur = new Joueur(20, 20, 0, 0, 0, 0, 0, 0);
    Personnage joueur2 = new Joueur(20, 20, 0, 2, 0, 0, 0, 0);


    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(6, frappeDouble.degats);
        assertFalse(frappeDouble.getAmelioree());

        // avec amélioration
        ((FrappeDouble)frappeDouble).amelioration();
        assertEquals(9, frappeDouble.degats);
        assertTrue(frappeDouble.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans force
        assertEquals(100, ennemi.getPv());
        ((FrappeDouble)frappeDouble).effet(ennemi, joueur); // degats = 6 x 2
        assertEquals(88, ennemi.getPv()); // pv = 100 - 12 = 88
        
        ((FrappeDouble)frappeDouble).amelioration();
        ((FrappeDouble)frappeDouble).effet(ennemi, joueur); // degats = 9 x 2
        assertEquals(70, ennemi.getPv()); // pv = 88 - 18 = 70

        // Test avec 2 de force
        ((FrappeDouble)frappeDouble2).effet(ennemi, joueur2); // degats = (6 + 2) x 2 = 16 
        assertEquals(54, ennemi.getPv()); // pv = 70 - 16 = 54
        
        ((FrappeDouble)frappeDouble2).amelioration();
        ((FrappeDouble)frappeDouble2).effet(ennemi, joueur2); // degats = (9 + 2) x 2 = 22
        assertEquals(32, ennemi.getPv()); // pv = 54 - 22 = 32 
    }
}
