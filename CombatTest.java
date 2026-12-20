/**
 * Tests unitaires pour la classe Combat.
 * @author Nathan MENANTEAU-PION
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

public class CombatTest {

    Compendium compendium = new Compendium();
    Joueur bob = new Joueur();

    /**
     * Test le constructeur de combat et vérifie que le nombre d'ennemis est correct, que le joueur est bien dans le tour, et que la récompense est initialisée à 0.
     */
    @Test
    void testCombat() {
        Combat enfer = new Combat(bob);
        int n = 1;
        System.err.println(enfer.getNbEnnemi());
            for (Personnage perso : enfer.getTour()) {
                if (n==1){
                    assertTrue(perso instanceof Joueur);
                }
            System.out.println(perso.getId());
            n++;
        }
        System.err.println(enfer.getRecompense());
        assertFalse(enfer.getVictoire());
    }

    @Test
    void testAjoutEnnemiBoss() {
        Combat combat = new Combat(bob);
        int tailleAvant = combat.getTour().size();

        combat.ajoutEnnemiBoss();

        assertEquals(tailleAvant + 1, combat.getTour().size());
        assertTrue(combat.getTour().get(combat.getTour().size() - 1) instanceof EnnemiBoss);
}

    @Test
    void testAjoutEnnemiSimple() {
        Combat combat = new Combat(bob);

        combat.ajoutEnnemiSimple();

        assertEquals(combat.getRecompense(),combat.getNbEnnemi()*30*2 );
}

   @Test
void testCheckIfDeadAbandonFalseJoueurVivantEnnemisVivants() {
    Combat combat = new Combat(bob);
    bob.setPv(10);

    combat.checkIfDeadAbandonFalsePourTest();

    assertEquals(10, bob.getPv());          
    assertFalse(combat.getTermine());       
    assertFalse(combat.getVictoire());
    assertTrue(combat.aEncoreDesEnnemis());
}

@Test
void testCheckIfDeadAbandonFalseJoueurMortContinue() {
    Combat combat = new Combat(bob);
    bob.setPv(0);

    combat.checkIfDeadAbandonFalsePourTest();

    assertEquals(bob.getPvMax(), bob.getPv());  
    assertFalse(combat.getTermine());           
    assertFalse(combat.getVictoire());
}

@Test
void testCheckIfDeadAbandonFalseEnnemisMortsVictoire() {
    Combat combat = new Combat(bob);
    for (Personnage perso : combat.getTour()) {
        if (perso instanceof Ennemi) {
            perso.setPv(0);
        }
    }

    combat.checkIfDeadAbandonFalsePourTest();

    assertEquals(0, combat.getNbEnnemi());
    assertFalse(combat.aEncoreDesEnnemis());
    assertTrue(combat.getTermine());
    assertTrue(combat.getVictoire());
    assertEquals(1, combat.getTour().size());
    assertTrue(combat.getTour().get(0) instanceof Joueur);
}

    @Test
    void testChoixCible() {
        Combat enfer = new Combat(bob);
        Personnage ennemi = enfer.choixCible(enfer.getTour(), 1);
        assertEquals(1, ((Ennemi)ennemi).getVersion());
    }

    @Test
    void testaEncoreDesEnnemis() {
        Combat enfer = new Combat(bob);
        assertTrue(enfer.aEncoreDesEnnemis());
        for (Personnage perso : enfer.getTour()) {
            if (perso instanceof Ennemi) {
            perso.setPv(0);
        }
    }
    assertFalse(enfer.aEncoreDesEnnemis());
    }

    @Test
    void testCombatGagne() {
        Combat enfer = new Combat(bob);
        enfer.combatGagne();
        assertFalse(enfer.getVictoire());
        bob.setPv(0);
        enfer.combatGagne();
        assertFalse(enfer.getVictoire());
        enfer.setNbEnnemi(0);
        enfer.combatGagne();
        assertFalse(enfer.getVictoire());
        bob.setPv(10);
        for (Personnage perso : enfer.getTour()) {
        if (perso instanceof Ennemi) {
            perso.setPv(0);
        }
    }
        enfer.combatGagne();
        assertTrue(enfer.getVictoire());
    }

    @Test
    void testRandomEnnemiType() {
        Combat enfer = new Combat(bob);
        int num = enfer.randomEnnemiType();
        assertTrue(num <=100 && num >=0);
    }

    @Test
    void testRandomNbEnnemi() {
        Combat enfer = new Combat(bob);
        int num = enfer.randomNbEnnemi();
        assertTrue(num <=3 && num >=1);
    }

        @Test
    void testRecompenseSansVictoire() {
        Combat enfer = new Combat(bob);
        enfer.setRecompense(100);
        assertFalse(enfer.getVictoire());

        int argentAvant = bob.getArgent();
        int tailleDeckAvant = bob.getDeck().size();

        enfer.recompense();

        assertEquals(argentAvant, bob.getArgent());
        assertEquals(tailleDeckAvant, bob.getDeck().size());
    }

    @Test
    void testRecompenseJoueurMort() {
        Combat enfer = new Combat(bob);
        enfer.setRecompense(100);

        // tous les ennemis sont morts mais le joueur aussi : pas de victoire
        for (Personnage perso : enfer.getTour()) {
            if (perso instanceof Ennemi) {
                perso.setPv(0);
            }
        }
        bob.setPv(0);
        enfer.combatGagne();
        assertFalse(enfer.getVictoire());

        int argentAvant = bob.getArgent();
        int tailleDeckAvant = bob.getDeck().size();

        enfer.recompense();

        assertEquals(argentAvant, bob.getArgent());
        assertEquals(tailleDeckAvant, bob.getDeck().size());
    }

        @Test
    void testRecompenseVictoire() {
        Combat enfer = new Combat(bob);
        enfer.setRecompense(100);

        // on tue tous les ennemis pour que le joueur gagne
        for (Personnage perso : enfer.getTour()) {
            if (perso instanceof Ennemi) {
                perso.setPv(0);
            }
        }
        enfer.combatGagne();
        assertTrue(enfer.getVictoire());

        int argentAvant = bob.getArgent();
        int tailleDeckAvant = bob.getDeck().size();

        enfer.recompenseTest();

        // le joueur a reçu l'argent et une carte
        assertEquals(argentAvant + 100, bob.getArgent());
        assertEquals(tailleDeckAvant + 1, bob.getDeck().size());
        // la carte ajoutée vient bien du compendium
        Carte ajoutee = bob.getDeck().get(bob.getDeck().size() - 1);
        assertTrue(Compendium.getCartes().contains(ajoutee));
    }

    @Test
    void testAbondonTrue() {
        Combat enfer = new Combat(bob);
        assertTrue(enfer.testAbandonTrue());
        assertTrue(bob.getPv() == bob.getPvMax());
    }

}
