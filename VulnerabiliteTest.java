//Marc BONNIN

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class VulnerabiliteTest{
    Carte vulnerabilite = new Vulnerabilite();
    Joueur joueur = new Joueur();
    Joueur joueur2 = new Joueur();
    Ennemi ennemi = new Ennemi(50, 20);


    @Test 
    void testAmelioration (){
        //sans amélioration
        assertEquals(0, vulnerabilite.getBouclier());
        assertFalse(vulnerabilite.getAmelioree());

        //avec amélioration
        ((Vulnerabilite)vulnerabilite).amelioration();
        assertEquals(3, vulnerabilite.getBouclier());
        assertTrue(vulnerabilite.getAmelioree());
    }

    @Test 
    void testEffet(){
        //sans amélioration
        assertEquals(50, ennemi.getPv());
        ((Vulnerabilite)vulnerabilite).effet(joueur, ennemi); //applique la vulnérabilité sur l'ennemi
        assertTrue(ennemi.getVulnerable());
        ennemi.recoitDegats(5);
        assertEquals(42, ennemi.getPv()); //roundMath() arrondit au supérieur : 50 - (5*1.5) = 42

        //avec amélioration

            //sans dextérité
        assertEquals(joueur.getBouclier(), 0);
        assertEquals(42, ennemi.getPv());
        ((Vulnerabilite)vulnerabilite).amelioration();
        ((Vulnerabilite)vulnerabilite).effet(joueur, ennemi); //applique la vulnérabilité sur l'ennemi et le bouclier sur le joueur
        assertTrue(ennemi.getVulnerable());
        ennemi.recoitDegats(5);
        assertEquals(34, ennemi.getPv()); //roundMath() arrondit au supérieur : 42 - (5*1.5) = 34
        assertEquals(joueur.getBouclier(), 3);

            //avec dextérité
         assertEquals(joueur2.getBouclier(), 0);
        assertEquals(34, ennemi.getPv());
        ((Vulnerabilite)vulnerabilite).amelioration();
        ((Vulnerabilite)vulnerabilite).effet(joueur2, ennemi); //applique la vulnérabilité sur l'ennemi et le bouclier sur le joueur
        assertTrue(ennemi.getVulnerable());
        ennemi.recoitDegats(5);
        assertEquals(26, ennemi.getPv()); //roundMath() arrondit au supérieur : 34 - (5*1.5) = 26
        assertEquals(joueur2.getBouclier(), 3);
      }
}