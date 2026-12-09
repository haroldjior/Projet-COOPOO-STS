// Bélinda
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
        Personnage cible = new Personnage(100, 100, 0, 10, 10);

        // 1. Test ATTAQUE : 100 - 20 = 80 PV
        boss.prochaineAction(); // Sélectionne la 1ère action de la liste du boss
        boss.attaquer(cible);
        assertEquals(80, cible.getPv()); // vérifie que les PV de la cible ont diminué

        // 2. Test MALUS : rend la cible vulnérable
        boss.prochaineAction(); // Sélectionne la 1ère action de la liste du boss
        boss.attaquer(cible);
        assertTrue(cible.getVulnerable()); // vérifie que la cible est passé en vulnerable = TRUE

        // 3. Test BONUS : 80 - ((20 + 2) * 1.5) = 80 - 33 = 47 PV
        boss.prochaineAction(); // Sélectionne la 1ère action de la liste du boss
        boss.attaquer(cible);
        assertEquals(47, cible.getPv()); // vérifie que les PV de la cible soit = à 47

        // 4. Test DEFENSE : +5 bouclier pour le boss
        boss.prochaineAction(); // Sélectionne la 1ère action de la liste du boss
        boss.attaquer(cible);
        assertEquals(5, boss.getBouclier());  // vérifie que le bouclier du boss soit = à 5

    }

    @Test
    void testGetAction() {
        EnnemiSimple simple = new EnnemiSimple();
        // Prépare la liste exacte des actions attendues pour comparaison
        List<Action> actionsAttendues = Arrays.asList(Action.ATTAQUE, Action.DEFENSE);
        // Vérifie que la liste renvoyée par getAction() correspond bien aux actions attendues
        assertEquals(actionsAttendues, simple.getAction());

    }

    @Test
    void testGetDegats() {
        EnnemiElite elite = new EnnemiElite();
        // Vérifie que la méthode getDegats() retourne bien la valeur 15
        assertEquals(15, elite.getDegats());

    }

    @Test
    void testProchaineAction() {
        // Crée un ennemi simple
        EnnemiSimple simple = new EnnemiSimple();
        // Rend l'ennemi vulnérable pour vérifier si prochaineAction() annule cet état
        simple.setVulnerable(true);

        // Vérifie que le 1er appel retourne ATTAQUE (1ère action de la liste)
        assertEquals(Action.ATTAQUE, simple.prochaineAction());
        // Vérifie que l'état vulnérable de l'ennemi a bien été réinitialisé à false
        assertFalse(simple.getVulnerable());

        // Vérifie que le 2ème action  retourne DEFENSE 
        assertEquals(Action.DEFENSE, simple.prochaineAction());
        // Vérifie que le 3ème action retourne de nouveau ATTAQUE
        assertEquals(Action.ATTAQUE, simple.prochaineAction());

    }

    @Test
    void testRecoitDegats() {
        // Crée un ennemi simple
        EnnemiSimple simple = new EnnemiSimple();

       
        // Donne 10 points de bouclier à l'ennemi
        simple.setBouclier(10);
        // Inflige 6 dégâts à l'ennemi
        simple.recoitDegats(6);
        // Vérifie que l'ennemi n'a perdu aucun PV (toujours à 50)
        assertEquals(50, simple.getPv());
        // Vérifie que le bouclier a absorbé les 6 dégâts et est passé à 4 (10 - 6)
        assertEquals(4, simple.getBouclier());


        // Dégâts reçus en étant vulnérable
        // Rend l'ennemi vulnérable (dégâts multipliés par 1.5)
        simple.setVulnerable(true);
        // Inflige 10 dégâts, qui deviennent 15 dégâts (10 * 1.5)
        simple.recoitDegats(10);
        // Vérifie que les PV sont passés à 20 (35 - 15)
        assertEquals(39, simple.getPv());

        // Dégâts mortels (PV bloqués à 0) 
        // Inflige 100 dégâts (plus que les 20 PV restants)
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
