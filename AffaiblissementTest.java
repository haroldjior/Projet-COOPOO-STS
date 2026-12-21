//Marc BONNIN (tout le fichier)
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AffaiblissementTest{
    Affaiblissement affaiblissement = new Affaiblissement();

    @Test
    void testAmelioration(){
        // sans amélioration
        assertEquals(0, affaiblissement.getDegats());
        assertFalse(affaiblissement.amelioree);

        // avec amélioration
        affaiblissement.amelioration();
        assertEquals(3, affaiblissement.getDegats());
        assertTrue(affaiblissement.amelioree);
    }

    @Test 
    void testEffet(){
        affaiblissement = new Affaiblissement();
        Joueur joueur = new Joueur();
        Ennemi ennemi = new Ennemi(50, 10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur); // position 0
        personnages.add(ennemi); // position 1

        // Version de base : applique Affaiblit sans dégâts
        affaiblissement.effet(personnages, 1);
        assertEquals(50, ennemi.getPv());
        assertTrue(ennemi.getAffaibli());

        // Version améliorée sans force : 3 dégâts
        affaiblissement.amelioration();
        affaiblissement.effet(personnages, 1);
        assertEquals(47, ennemi.getPv()); // 50 - 3

        // Version améliorée avec 3 de force : 3 + 3 = 6 dégâts
        joueur.setForce(3);
        affaiblissement.effet(personnages, 1);
        assertEquals(41, ennemi.getPv()); // 47 - 6
    }

    @Test
    void testEffetJoueurAffaibli(){
        affaiblissement = new Affaiblissement();
        affaiblissement.amelioration();
        Joueur joueur = new Joueur();
        Ennemi ennemi = new Ennemi(50, 10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);
        joueur.setAffaibli(true);

        // Joueur affaibli sans force : 3 * 0,75 = 2,25 arrondi à 2
        affaiblissement.effet(personnages, 1);
        assertEquals(48, ennemi.getPv()); // 50 - 2

        // Joueur affaibli avec 2 de force : (3 + 2) * 0,75 = 3,75 arrondi à 4
        joueur.setForce(2);
        affaiblissement.effet(personnages, 1);
        assertEquals(44, ennemi.getPv()); // 48 - 4
    }
}