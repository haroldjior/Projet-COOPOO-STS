//Ilan

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class FrappeDoubleTest {

    Carte frappeDouble = new FrappeDouble();
    Carte frappeDouble2 = new FrappeDouble();
    Personnage ennemi = new Ennemi(100, 0);
    Personnage joueur = new Joueur();
    Personnage joueur2 = new Joueur();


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
        joueur2.setForce(2);
        ((FrappeDouble)frappeDouble2).effet(ennemi, joueur2); // degats = (6 + 2) x 2 = 16 
        assertEquals(54, ennemi.getPv()); // pv = 70 - 16 = 54
        
        ((FrappeDouble)frappeDouble2).amelioration();
        ((FrappeDouble)frappeDouble2).effet(ennemi, joueur2); // degats = (9 + 2) x 2 = 22
        assertEquals(32, ennemi.getPv()); // pv = 54 - 22 = 32 
    }

        @Test
    void testEffetJoueurAffaibli() {
        joueur.setAffaibli(true);

        // Affaibli sans force : 6 * 0,75 = 4,5 arrondi à 5 par coup, x 2
        ((FrappeDouble)frappeDouble).effet(ennemi, joueur);
        assertEquals(90, ennemi.getPv()); // 100 - 10

        // Affaibli avec 2 de force : (6 + 2) * 0,75 = 6 par coup, x 2
        joueur.setForce(2);
        ((FrappeDouble)frappeDouble).effet(ennemi, joueur);
        assertEquals(78, ennemi.getPv()); // 90 - 12

        // Version améliorée, affaibli avec 2 de force : (9 + 2) * 0,75 = 8,25 arrondi à 8 par coup, x 2
        ((FrappeDouble)frappeDouble).amelioration();
        ((FrappeDouble)frappeDouble).effet(ennemi, joueur);
        assertEquals(62, ennemi.getPv()); // 78 - 16
    }
}
