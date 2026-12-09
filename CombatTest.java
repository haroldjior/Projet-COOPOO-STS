import org.junit.jupiter.api.Test;
<<<<<<< HEAD

public class CombatTest {

    Combat combat = new Combat(); 
    System

    @Test
    void testAjoutEnnemiBoss() {

    }

    @Test
    void testAjoutEnnemiElite() {

    }

    @Test
    void testAjoutEnnemiSimple() {
=======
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
    void testCheckIfDeadTrue() {
        Combat combat = new Combat (bob);
        bob.setPv(0);
        combat.checkIfDead();
        assertTrue(combat.getTermine());
    }
        @Test
    void testCheckIfDeadFalse() {
        Combat combat = new Combat (bob);
        bob.setPv(10);
        combat.checkIfDead();
        assertFalse(combat.getTermine());
    }

        @Test
    void testCheckIfDeadEnnemi() {
        Combat combat = new Combat (bob);
        System.err.println(combat.getNbEnnemi());
            for (Personnage perso : combat.getTour()){
                if (perso instanceof Ennemi){
                    perso.setPv(0);
                }
            }
        combat.checkIfDead();
        System.err.println(combat.getNbEnnemi());
        assertTrue(combat.getTermine());


    }


    @Test
    void testChoixCible() {

    }

    @Test
    void testCombatGagne() {

    }

    @Test
    void testDeroulementCombat() {
>>>>>>> 066989ac1b97491986a0ee71c7e64862164bab1a

    }

    @Test
    void testEstTermine() {

    }

    @Test
<<<<<<< HEAD
    void testGetNbEnnemi() {

    }

    @Test
    void testGetTermine() {

    }

    @Test
    void testGetTour() {

    }

    @Test
=======
>>>>>>> 066989ac1b97491986a0ee71c7e64862164bab1a
    void testRandomEnnemiType() {

    }

    @Test
    void testRandomNbEnnemi() {

    }

    @Test
<<<<<<< HEAD
    void testSetNbEnnemi() {
=======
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
>>>>>>> 066989ac1b97491986a0ee71c7e64862164bab1a

    }
}
