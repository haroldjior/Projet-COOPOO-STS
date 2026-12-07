// Ilan

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class FrappeTest {

    Carte frappe = new Frappe();
    Carte frappe2 = new Frappe();
    Personnage ennemi = new Ennemi(50, 0);
    Personnage joueur = new Joueur(20, 20, 0, 0, 0, 0, 0, 0);
    Personnage joueur2 = new Joueur(20, 20, 0, 2, 0, 0, 0, 0);

    @Test
    void testAmelioration() {
        // sans amélioration
        assertEquals(6, frappe.degats);
        assertFalse(frappe.getAmelioree());

        // avec amélioration
        ((Frappe)frappe).amelioration();
        assertEquals(9, frappe.degats);
        assertTrue(frappe.getAmelioree());
    }

    @Test
    void testEffet() {
        // Test sans force
        assertEquals(50, ennemi.getPv());
        ((Frappe)frappe).effet(ennemi, joueur); // degats = 6
        assertEquals(44, ennemi.getPv()); // pv = 50 - 6 = 44
        
        ((Frappe)frappe).amelioration();
        ((Frappe)frappe).effet(ennemi, joueur); // degats = 9
        assertEquals(35, ennemi.getPv()); // pv = 44 - 9 = 35

        // Test avec 2 de force
        ((Frappe)frappe2).effet(ennemi, joueur2); // degats = 6 + 2 = 8 
        assertEquals(27, ennemi.getPv()); // pv = 35 - 8 = 27
        
        ((Frappe)frappe2).amelioration();
        ((Frappe)frappe2).effet(ennemi, joueur2); // degats = 9 + 2 = 11
        assertEquals(16, ennemi.getPv()); // pv = 27 - 11 = 16
    }
}
