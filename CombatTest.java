import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

public class CombatTest {

    Compendium compendium = new Compendium();
    Joueur bob = new Joueur();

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
        

    }

    @Test
    void testCombatGagne() {

    }

    @Test
    void testDeroulementCombat() {

    }

    @Test
    void testEstTermine() {

    }

    @Test
    void testRandomEnnemiType() {

    }

    @Test
    void testRandomNbEnnemi() {

    }

    @Test
    void testRecompense() {

    }

    @Test
    void testSkillIssue() {

    }

    @Test
    void testTourEnnemi() {

    }

    @Test
    void testTourJoueur() {

    }

}
