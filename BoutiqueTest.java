
// @author Acélie et Nathan
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;


import org.junit.jupiter.api.Test;

public class BoutiqueTest {

    Compendium compendium = new Compendium();


        @Test
    void testAchatReussi() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(100);
        int tailleDeckAvant = joueur.getDeck().size();
        Carte carte = boutique.getEtale().get(0);

        boutique.achat(joueur, carte);

        assertEquals(tailleDeckAvant + 1, joueur.getDeck().size());
        assertTrue(joueur.getDeck().contains(carte));
        assertEquals(50, joueur.getArgent());
    }

    @Test
    void testAchatPasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(20);
        int tailleDeckAvant = joueur.getDeck().size();
        Carte carte = boutique.getEtale().get(0);

        boutique.achat(joueur, carte);

        assertEquals(tailleDeckAvant, joueur.getDeck().size());
        assertFalse(joueur.getDeck().contains(carte));
        assertEquals(20, joueur.getArgent());
    }

    @Test
    void testAchatAucuneCarteSelectionnee() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(100);
        int tailleDeckAvant = joueur.getDeck().size();

        boutique.achat(joueur, null); 

        assertEquals(tailleDeckAvant, joueur.getDeck().size());
        assertEquals(100, joueur.getArgent());
    }
    
     @Test
    void testAmeliorerCartePasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); 
        joueur.setArgent(10);;
        Carte frappe = new Frappe();
        joueur.ajouterCarteDeck(frappe);

        boutique.ameliorerCarte(joueur);

        assertFalse(frappe.getAmelioree());
        assertEquals(6, frappe.getDegats());
        assertEquals(10, joueur.getArgent());
    }

        @Test
    void testAmeliorerCarteAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(100);
        Carte frappe = new Frappe(); 
        joueur.ajouterCarteDeck(frappe);
        assertFalse(frappe.getAmelioree());

        boutique.ameliorerCarte(joueur, frappe);

        assertTrue(frappe.getAmelioree());
        assertEquals(9, frappe.getDegats());
        assertEquals(50, joueur.getArgent());
    }

     @Test
    void testRetirerCartePasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(30); // < 50
        Carte frappe = new Frappe();
        joueur.ajouterCarteDeck(frappe);
        int tailleDeckAvant = joueur.getDeck().size();

        boutique.retirerCarte(joueur); 

        assertEquals(tailleDeckAvant, joueur.getDeck().size());
        assertTrue(joueur.getDeck().contains(frappe));
        assertEquals(30, joueur.getArgent());
    }

    @Test
    void testRetirerCarteAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur();
        joueur.setArgent(100);
        Carte frappe = new Frappe();
        joueur.ajouterCarteDeck(frappe);
        int tailleDeckAvant = joueur.getDeck().size();

        boutique.retirerCarte(joueur, frappe);

        assertEquals(tailleDeckAvant - 1, joueur.getDeck().size());
        assertFalse(joueur.getDeck().contains(frappe));
        assertEquals(50, joueur.getArgent());
    }


@Test
    void testCreationEtale() {
        Boutique boutique = new Boutique();

        assertEquals(3, boutique.getEtale().size());

        for (Carte carte : boutique.getEtale()) {
            assertNotNull(carte);
        }
    }

}


