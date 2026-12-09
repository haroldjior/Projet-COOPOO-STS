// Acélie
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class BoutiqueTest {

    Compendium compendium = new Compendium();

    // Sauvegarde de l'entrée standard d'origine pour la restaurer après chaque test
    private final InputStream systemInOriginal = System.in;

    @AfterEach
    void restaurerSystemIn() {
        System.setIn(systemInOriginal);
    }

    /**
     * Simule la saisie d'un numéro au clavier pour répondre à Scanner(System.in)
     */
    private void simulerSaisieUtilisateur(String saisie) {
        ByteArrayInputStream entreeSimulee = new ByteArrayInputStream((saisie + "\n").getBytes());
        System.setIn(entreeSimulee);
    }

    @Test
    void testAchatReussi() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 100 pièces
        joueur.setArgent(100);

        // Simule le choix de la 1ère carte de l'étal
        simulerSaisieUtilisateur("1");
        boutique.achat(joueur);

        // L'étal doit contenir 3 cartes, le deck du joueur 1 carte, et son argent doit passer à 50
        assertEquals(3, boutique.getEtale().size());
        assertEquals(1, joueur.getDeck().size());
        assertEquals(50, joueur.getArgent());
        assertTrue(joueur.getDeck().contains(boutique.getEtale().get(0)));
    }

    @Test
    void testAchatPasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 20 pièces (< 50)
        joueur.setArgent(20);
        simulerSaisieUtilisateur("1");
        boutique.achat(joueur);

        // Le deck reste vide et l'argent ne change pas
        assertEquals(0, joueur.getDeck().size());
        assertEquals(20, joueur.getArgent());
    }

    @Test
    void testRetirerCarteReussi() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 100 pièces
        joueur.setArgent(100);
        Carte frappe = new Frappe();
        Carte defense = new Defense();
        joueur.ajouterCarteDeck(frappe);
        joueur.ajouterCarteDeck(defense);

        // Simule le choix de retirer la 1ère carte (frappe)
        simulerSaisieUtilisateur("1");
        boutique.retirerCarte(joueur);

        assertEquals(1, joueur.getDeck().size());
        assertFalse(joueur.getDeck().contains(frappe));
        assertTrue(joueur.getDeck().contains(defense));
        assertEquals(50, joueur.getArgent());
    }

    @Test
    void testRetirerCartePasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 30 pièces (< 50)
        joueur.setArgent(30);
        Carte frappe = new Frappe();
        joueur.ajouterCarteDeck(frappe);

        boutique.retirerCarte(joueur);

        // La carte est toujours dans le deck et l'argent n'a pas bougé
        assertEquals(1, joueur.getDeck().size());
        assertEquals(30, joueur.getArgent());
    }

    @Test
    void testAmeliorerCarteReussi() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 100 pièces
        joueur.setArgent(100);
        Carte frappe = new Frappe(); // 6 dégâts de base, 9 une fois améliorée
        joueur.ajouterCarteDeck(frappe);

        assertFalse(frappe.getAmelioree());

        // Simule le choix d'améliorer la 1ère carte
        simulerSaisieUtilisateur("1");
        boutique.ameliorerCarte(joueur);

        assertTrue(frappe.getAmelioree());
        assertEquals(9, frappe.getDegats());
        assertEquals(50, joueur.getArgent());
    }

    @Test
    void testAmeliorerCartePasAssezDArgent() {
        Boutique boutique = new Boutique();
        Joueur joueur = new Joueur(); // 10 pièces (< 50)
        joueur.setArgent(10);;
        Carte frappe = new Frappe();
        joueur.ajouterCarteDeck(frappe);

        boutique.ameliorerCarte(joueur);

        assertFalse(frappe.getAmelioree());
        assertEquals(6, frappe.getDegats());
        assertEquals(10, joueur.getArgent());
    }
}
