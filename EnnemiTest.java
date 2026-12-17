// Bélinda et Marc
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class EnnemiTest {
    @Test
    void testAttaquer() {
        EnnemiBoss boss = new EnnemiBoss();
        boss.setListeActionPourTests(boss.actions);
        Personnage cible = new Personnage(100);

        boss.attaquer(cible);                       // ATTAQUE
        assertEquals(80, cible.getPv());

        boss.prochaineAction(); boss.attaquer(cible);   // DEFENSE
        assertEquals(5, boss.getBouclier());

        boss.prochaineAction(); boss.attaquer(cible);   // BONUS
        assertEquals(2, boss.getForce());

        boss.prochaineAction(); boss.attaquer(cible);   // MALUS
        assertTrue(cible.getAffaibli());
}

    @Test
    void testGetAction() {
        EnnemiSimple simple = new EnnemiSimple();
        simple.setListeActionPourTests(simple.actions);
        assertEquals(Action.ATTAQUE, simple.getAction());

    }

    @Test
    void testGetDegats() {
        EnnemiElite elite = new EnnemiElite();
        // Vérifie que la méthode getDegats() retourne bien la valeur 15
        assertEquals(15, elite.getDegats());

    }

    @Test
    void testProchaineAction() {
       EnnemiSimple simple = new EnnemiSimple();
        simple.setListeActionPourTests(simple.actions);
        simple.setVulnerable(true);
        assertEquals(Action.DEFENSE, simple.prochaineAction());
        assertFalse(simple.getAffaibli());
        assertEquals(Action.BONUS, simple.prochaineAction());
        assertEquals(Action.MALUS, simple.prochaineAction());
        assertEquals(Action.ATTAQUE, simple.prochaineAction()); // retour au début

    }

    @Test
    void testRecoitDegats() {
        // Crée un ennemi simple
        EnnemiSimple simple = new EnnemiSimple();

       
        // Donne 10 points de bouclier à l'ennemi
        simple.setBouclier(10);
        // Inflige 6 dégâts à l'ennemi
        simple.recoitDegats(6);
        // Vérifie que l'ennemi n'a perdu aucun PV (toujours à 6)
        assertEquals(6, simple.getPv());
        // Vérifie que le bouclier a absorbé les 6 dégâts et est passé à 4 (10 - 6)
        assertEquals(4, simple.getBouclier());


        // Dégâts reçus en étant vulnérable
        // Rend l'ennemi vulnérable (dégâts multipliés par 1.5)
        simple.setVulnerable(true);
        // Inflige 3 dégâts, qui deviennent 5 dégâts (3 * 1.5 arrondi au supérieur)
        simple.recoitDegats(3);
        // Vérifie que les PV sont passés à 5 (6 - 5 dont 4 absorbés par le bouclier)
        assertEquals(5, simple.getPv());
        // Vérifie que le bouclier est complètement consommé et égal à 0
        assertEquals(0, simple.getBouclier());

        // Dégâts mortels (PV bloqués à 0) 
        // Inflige 100 dégâts (plus que les 5 PV restants)
        simple.recoitDegats(100);
        // Vérifie que les PV sont bloqués à 0 et ne deviennent pas négatifs
        assertEquals(0, simple.getPv());
    }



    

    @Test
    void testSetDegats() {
        // Crée un ennemi simple (qui possède 10 dégâts par défaut)
        EnnemiSimple simple = new EnnemiSimple();
        // Modifie la valeur des dégâts de l'ennemi à 25
        simple.setDegats(25);

        // Vérifie que getDegats() retourne bien la nouvelle valeur 25
        assertEquals(25, simple.getDegats());

    }
    
}
