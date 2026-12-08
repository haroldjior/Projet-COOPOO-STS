import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AffaiblissementTest{
    Affaiblissement affaiblissement = new Affaiblissement();
    Joueur joueur = new Joueur();
    Ennemi ennemi = new Ennemi(50, 10);


    @Test
    void testAmelioration(){
        //sans amélioration
        assertEquals(0, affaiblissement.getDegats());
        assertFalse(affaiblissement.amelioree);

        //avec amélioration
        affaiblissement.amelioration();
        assertEquals(3, affaiblissement.getDegats());
        assertTrue(affaiblissement.amelioree);
    }

    @Test 
    void testEffet(){
        affaiblissement = new Affaiblissement();
        Joueur joueur = new Joueur();
        Ennemi ennemi = new Ennemi(50,10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur); //ajout en position 0
        personnages.add(ennemi); //ajout en position 1
        affaiblissement.effet(personnages,1); //simulation de ciblage de l'ennemi
        assertEquals(50, ennemi.getPv());
        assertTrue(ennemi.getAffaibli());
        affaiblissement.amelioration(); //test avec la version améliorée qui inflige des dégâts
        joueur.setForce(3); //test avec un ennemi avec 3 de force
        affaiblissement.effet(personnages,1);
        assertEquals(44, ennemi.getPv());

    }


}