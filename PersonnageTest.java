//Bélinda
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class PersonnageTest {
    @Test
    void testAttaquer() {
        // Crée un ennemi simple qui fait 10 de dégats
        EnnemiSimple attaquant = new EnnemiSimple();
        // Crée un personnage cible
        Personnage cible = new Personnage(100, 100, 0, 10, 10);

        // prend sa prochaine action
        attaquant.prochaineAction();
        // attaque la cible
        attaquant.attaquer(cible);

        // vérifie que la cible a perdu 10 PV (100 - 10 = 90)
        assertEquals(90, cible.getPv());

    }

    @Test
    void testGetAffaibli() {
        // crée un personnage 
        Personnage p = new Personnage(100, 100, 0, 10, 10);
        // vérifie que retourne false
        assertFalse(p.getAffaibli());

    }

    @Test
    void testGetBouclier() {
        // crée un personnage avec 15 de bouclier
        Personnage p = new Personnage(80, 80, 15, 10, 10);
        // vérifie que bouclier =  15
        assertEquals(15, p.getBouclier());

    }

    @Test
    void testGetDexterite() {
        // créer un personnage avec 3
        Personnage p = new Personnage(80, 80, 0, 10, 3);
        // vérifie que la dext est bien à 3
        assertEquals(3, p.getDexterite());

    }

    @Test
    void testGetForce() {
        // créer un personnage avec 10 de force
        Personnage p = new Personnage(80, 80, 0, 10, 0);
        // vérifi que la force soit à 10
        assertEquals(10, p.getForce());

    }

    @Test
    void testGetId() {
        //créer deux personnages pour vérifier que leur id  n'est pas le même
        Personnage p1 = new Personnage(80, 80, 0, 0, 0);
        Personnage p2 = new Personnage(80, 80, 0, 0, 0);
        assertNotEquals(p1.getId(), p2.getId());
        assertNotNull(p1.getId());

    }

    @Test
    void testGetPv() {
        // créer un personnage avec 80 de pV
        Personnage p = new Personnage(80, 80, 0, 0, 0);
        // vérifie que les pV soit à 80
        assertEquals(80, p.getPv());

    }

    @Test
    void testGetVulnerable() {
        // créer un personnage qui est vulnerable par default (FALSE)
        Personnage p = new Personnage(80, 80, 0, 0, 0);
        // vérifie qu'il soit bien à false
        assertFalse(p.getVulnerable());


    }

    @Test
    void testRecoitDegats() {
        // dégâts normaux sans bouclier
        Personnage p = new Personnage(100, 100, 0, 0, 0);
        p.recoitDegats(20);
        assertEquals(80, p.getPv());

        // dégâts avec bouclier
        p.setBouclier(15);
        p.recoitDegats(25); // le bouclier absorbe 15, il reste 10 de dégâts sur les PV (80 - 10 = 70)
        assertEquals(0, p.getBouclier()); // vérifie que le bouclier est vide
        assertEquals(70, p.getPv());

        // le personnage est vulnérable (dégâts multipliés par 1.5)
        p.setVulnerable(true);
        p.recoitDegats(10); // 10 * 1.5 = 15 de dégâts (70 - 15 = 55)
        assertEquals(55, p.getPv());

        // dégâts qui tue donc pv a 0
        p.setVulnerable(false); // vérifie qu'il n'est plus vulnérable
        p.recoitDegats(200); // recoit 200 de dégat
        assertEquals(0, p.getPv()); // vérifie que les pv soit bien à 0
    }

    @Test
    void testSetAffaibli() {
        // créer un personnage en false par défault
        Personnage p = new Personnage(80, 80, 0, 0, 0);
        // met en état affaibli
        p.setAffaibli(true);
        // vérifie que getAffaibli() est bien à true
        assertTrue(p.getAffaibli());

    }

    @Test
    void testSetBouclier() {
        // créer un personnage avec 0 de bouclier
        Personnage p = new Personnage(80, 80, 0, 0, 0);
        // Modifie le bouclier à 25
        p.setBouclier(5);
        // vérifie que getBouclier est bien à 5
        assertEquals(5, p.getBouclier());


    }

    @Test
    void testSetDexterite() {
        // créer un personnage avec 0 de dext
        Personnage p = new Personnage(80,80,0,0,0);
        // modifie la dext à 10
        p.setDexterite(10);
        // vérifie que getDexterite est bien à 10
        assertEquals(10, p.getDexterite());

    }

    @Test
    void testSetForce() {
        // créer un personnage avec 0 de force
        Personnage p = new Personnage(80,80,0,0,0);
        // modifie la forrce à 5
        p.setForce(5);
        // vérifie que la force est bien passée à 10
        assertEquals(5, p.getForce());


    }

    @Test
    void testSetPv() {
        // créer un personnage avec 50 de pV
        Personnage p = new Personnage(50,80,0,0,0);
        // modifie les pV à 80
        p.setPv(80);
        assertEquals(80, p.getPv());

    }

    @Test
    void testSetVulnerable() {
        // vunerable a false par default
        Personnage p = new Personnage(80,80,0,0,0);
        // modifie a true
        p.setVulnerable(true);
        assertEquals(true, p.getVulnerable());

    }

    @Test
    void testToString() {
        Personnage p = new Personnage(80, 80, 15, 5, 3);
        String resultat = p.toString();

        // Vérifie que la chaîne n'est ni nulle ni vide
        assertNotNull(resultat);
        assertFalse(resultat.isEmpty());

        // Vérifie que les statistiques du personnage apparaissent bien dans le texte retourné
        assertTrue(resultat.contains("80"));
        assertTrue(resultat.contains("80"));
        assertTrue(resultat.contains("15"));
        assertTrue(resultat.contains("5"));
        assertTrue(resultat.contains("3"));
    
    }

    @Test 
    void testRemiseAZero() {
        // créer un personnage avec affauiblie et vulnerable en True et bouclier à 10 
        Personnage p = new Personnage(80, 80, 15, 5, 3);
        p.setAffaibli(true);
        p.setVulnerable(true);
        p.setBouclier(10);
        p.remiseAZero();
        assertFalse(p.getVulnerable());
        assertFalse(p.getAffaibli());
        assertEquals(0, p.getBouclier());
        

    }
}
