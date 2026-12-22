//Marc BONNIN

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class PerceeTest{
    Carte percee = new Percee();
    Personnage joueur = new Joueur();
    Personnage joueurFort = new Joueur();
    Personnage ennemi1 = new Ennemi(60, 5);
    Personnage ennemi2 = new Ennemi(61, 5);
    List<Personnage> listePersonnages = new ArrayList<>();
    
    public List<Personnage> remplirListePersonnages(){
        listePersonnages.add(joueur);
        listePersonnages.add(ennemi1);
        listePersonnages.add(ennemi2);
        return listePersonnages;
    }

    @Test 
    void testAmelioration(){
        //sans amélioration
        assertEquals(9,percee.getDegats());
        assertFalse(percee.amelioree);

        //avec amélioration
        ((Percee)percee).amelioration();
        assertEquals(12, percee.getDegats());
        assertTrue(percee.amelioree);
    }

    @Test 
    void testEffet(){
        remplirListePersonnages();
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueur.getPv());
        assertEquals(51, ennemi1.getPv());
        assertEquals(52, ennemi2.getPv());
    }

    @Test 
    void testEffetAmeliore(){
        //joueur sans force
        remplirListePersonnages();
        ((Percee)percee).amelioration();
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueur.getPv()); //80-1 = 79
        assertEquals(48, ennemi1.getPv()); // 60-12 = 48
        assertEquals(49, ennemi2.getPv()); // 61-12 = 49
    }



    @Test 
    void testEffetAvecForce(){
        //joueur avec force
        joueurFort.setForce(2);
        remplirListePersonnages();
        listePersonnages.remove(0);
        listePersonnages.add(joueurFort);
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueurFort.getPv()); // les dégats ne s'appliquent qu'au premier joueur de la liste, le problème ne se pose pas dans une parie car elle ne contindra qu'un seul joueur
        assertEquals(49, ennemi1.getPv()); //60 - (9+2) = 49 (le joueurFort a 2 de force)
        assertEquals(50, ennemi2.getPv()); //61 - (9+2) = 50 (le joueurFort a 2 de force)

    }

        @Test 
    void testEffetJoueurAffaibli(){
        remplirListePersonnages();
        joueur.setAffaibli(true);
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueur.getPv());
        assertEquals(53, ennemi1.getPv()); // 60 - 9*0,75 = 60 - (6,75 arrondi à 7)
        assertEquals(54, ennemi2.getPv()); // 61 - 7
    }

    @Test 
    void testEffetJoueurAffaibliAvecForce(){
        remplirListePersonnages();
        joueur.setAffaibli(true);
        joueur.setForce(2);
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueur.getPv());
        assertEquals(52, ennemi1.getPv()); // 60 - (9+2)*0,75 = 60 - (8,25 arrondi à 8)
        assertEquals(53, ennemi2.getPv()); // 61 - 8
    }

    @Test 
    void testEffetAmelioreJoueurAffaibliAvecForce(){
        remplirListePersonnages();
        ((Percee)percee).amelioration();
        joueur.setAffaibli(true);
        joueur.setForce(2);
        ((Percee)percee).effet(listePersonnages);
        assertEquals(79, joueur.getPv());
        assertEquals(49, ennemi1.getPv()); // 60 - (12+2)*0,75 = 60 - (10,5 arrondi à 11)
        assertEquals(50, ennemi2.getPv()); // 61 - 11
    }

}