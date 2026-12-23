// Bélinda et Marc

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class EnnemiTest {
    //Fait par Bélinda KUBICKI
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
    //Fait par Bélinda KUBICKI
    @Test
    void testGetAction() {
        EnnemiSimple simple = new EnnemiSimple();
        simple.setListeActionPourTests(simple.actions);
        assertEquals(Action.ATTAQUE, simple.getAction());

    }
    //Fait par Bélinda KUBICKI
    @Test
    void testGetDegats() {
        EnnemiElite elite = new EnnemiElite();
        // Vérifie que la méthode getDegats() retourne bien la valeur 15
        assertEquals(15, elite.getDegats());

    }
    //Fait par Bélinda KUBICKI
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
    //Fait par Bélinda KUBICKI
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
        // Inflige 3 dégâts, qui deviennent 5 dégâts (3 * 1.5 arrondi au supérieur)
        simple.recoitDegats(3);
        // Vérifie que les PV sont passés à 49 (50 - 5 dont 4 absorbés par le bouclier)
        assertEquals(49, simple.getPv());
        // Vérifie que le bouclier est complètement consommé et égal à 0
        assertEquals(0, simple.getBouclier());

        // Dégâts mortels (PV bloqués à 0) 
        // Inflige 100 dégâts (plus que les 49 PV restants)
        simple.recoitDegats(100);
        // Vérifie que les PV sont bloqués à 0 et ne deviennent pas négatifs
        assertEquals(0, simple.getPv());
    }



    

    //Marc BONNIN
    @Test
    void testSetDegats() {
        // Crée un ennemi simple (qui possède 10 dégâts par défaut)
        EnnemiSimple simple = new EnnemiSimple();
        // Modifie la valeur des dégâts de l'ennemi à 25
        simple.setDegats(25);

        // Vérifie que getDegats() retourne bien la nouvelle valeur 25
        assertEquals(25, simple.getDegats());

    }

    //Marc BONNIN
        @Test
    void testAttaquerEnnemiAffaibli() {
        // Boss : 20 dégâts, liste d'actions connue (ATTAQUE en premier)
        EnnemiBoss boss = new EnnemiBoss();
        boss.setListeActionPourTests(boss.actions);
        Personnage cible = new Personnage(100);

        // Rend l'ennemi affaibli
        boss.setAffaibli(true);

        boss.attaquer(cible);                       // ATTAQUE
        // 20 * 0.75 = 15 dégâts : la cible passe de 100 à 85 PV
        assertEquals(85, cible.getPv());
    }

    //Marc BONNIN
    @Test
    void testAttaquerEnnemiAffaibliArrondi() {
        // Ennemi simple : 10 dégâts par défaut
        EnnemiSimple simple = new EnnemiSimple();
        simple.setListeActionPourTests(simple.actions);
        Personnage cible = new Personnage(100);

        simple.setAffaibli(true);

        simple.attaquer(cible);                     // ATTAQUE
        // 10 * 0.75 = 7.5 arrondi au supérieur = 8 dégâts : 100 - 8 = 92 PV
        assertEquals(92, cible.getPv());
    }

    //Marc BONNIN
    @Test
    void testAttaquerEliteAffaibliArrondi() {
        // Ennemi élite : 15 dégâts
        EnnemiElite elite = new EnnemiElite();
        elite.setListeActionPourTests(elite.actions);
        Personnage cible = new Personnage(100);

        elite.setAffaibli(true);

        elite.attaquer(cible);                      // ATTAQUE
        // 15 * 0.75 = 11.25 arrondi à 11 dégâts : 100 - 11 = 89 PV
        assertEquals(89, cible.getPv());
    }

    //Marc BONNIN
    @Test
    void testAttaquerEnnemiNonAffaibli() {
        // Sans affaiblissement, les dégâts ne sont pas réduits
        EnnemiBoss boss = new EnnemiBoss();
        boss.setListeActionPourTests(boss.actions);
        Personnage cible = new Personnage(100);

        assertFalse(boss.getAffaibli());
        boss.attaquer(cible);                       // ATTAQUE
        assertEquals(80, cible.getPv());
    }

    //Marc BONNIN
    @Test
    void testAttaquerCibleAffaibliePasDeReduction() {
        // C'est l'état de l'attaquant qui compte, pas celui de la cible
        EnnemiBoss boss = new EnnemiBoss();
        boss.setListeActionPourTests(boss.actions);
        Personnage cible = new Personnage(100);

        cible.setAffaibli(true);

        boss.attaquer(cible);                       // ATTAQUE
        // Le boss n'est pas affaibli : il inflige bien ses 20 dégâts
        assertEquals(80, cible.getPv());
    }

    //Marc BONNIN
    @Test
    void testAffaiblissementSansEffetSurAutresActions() {
        EnnemiBoss boss = new EnnemiBoss();
        boss.setListeActionPourTests(boss.actions);
        Personnage cible = new Personnage(100);

        boss.setAffaibli(true);

        boss.prochaineAction(); boss.attaquer(cible);   // DEFENSE
        assertEquals(5, boss.getBouclier());

        boss.prochaineAction(); boss.attaquer(cible);   // BONUS
        assertEquals(2, boss.getForce());

        boss.prochaineAction(); boss.attaquer(cible);   // MALUS
        assertTrue(cible.getAffaibli());

        // Aucune de ces actions n'inflige de dégâts
        assertEquals(100, cible.getPv());
    }
    
}
