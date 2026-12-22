//Marc BONNIN

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class CoupDeTonnerreTest{
    Carte coupDeTonnere = new CoupDeTonnerre();
    Carte frappe = new Frappe(); 
    Compendium compendium = new Compendium();
    Joueur joueur = new Joueur();
    Joueur joueurFort = new Joueur();
    Ennemi ennemi1 = new Ennemi(60, 5);
    Ennemi ennemi2 = new Ennemi(61, 5);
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
        assertEquals(4, coupDeTonnere.getDegats());
        assertFalse(coupDeTonnere.amelioree);

        //avec amélioration
        ((CoupDeTonnerre)coupDeTonnere).amelioration();
        assertEquals(8, coupDeTonnere.getDegats());
        assertTrue(coupDeTonnere.amelioree);
    }

    @Test 
    void testEffet(){
        remplirListePersonnages();
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(56, ennemi1.getPv());
        assertEquals(ennemi2.getPv(), 57); //vérifie que les dégats sont bien appliqués avant le statut (60-4 = 56)
        assertTrue(ennemi1.getVulnerable());
        assertTrue(ennemi2.getVulnerable()); 
        ((Frappe)frappe).effet(ennemi1,joueur);
        assertEquals(47, ennemi1.getPv()); //vérifie que le statut a bien été appliqué (56-(6*1.5) = 47)
        ((Frappe)frappe).effet(ennemi2,joueur);
        assertEquals(ennemi2.getPv(), 48);
    }

    @Test 
    void testEffetAmeliore(){
        remplirListePersonnages();
        ((CoupDeTonnerre)coupDeTonnere).amelioration();
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(52, ennemi1.getPv());
        assertTrue(ennemi1.getVulnerable());
        assertEquals(53, ennemi2.getPv());
        assertTrue(ennemi2.getVulnerable());
        ((Frappe)frappe).effet(ennemi1,joueur);
        assertEquals(43, ennemi1.getPv()); // (52 - (6*1.5) = 43)
        ((Frappe)frappe).effet(ennemi2, joueur);
        assertEquals(44, ennemi2.getPv()); // (53 - (6*1.5)= 44)
    }

    @Test 
    void testEffetAvecForce(){
        joueurFort.setForce(2);
        remplirListePersonnages();
        listePersonnages.remove(0);
        listePersonnages.add(joueurFort);
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(54, ennemi1.getPv());
        assertEquals(ennemi2.getPv(), 55); //vérifie que les dégats sont bien appliqués avant le statut (60-4 = 56)
        assertTrue(ennemi1.getVulnerable());
        assertTrue(ennemi2.getVulnerable()); 
        ((Frappe)frappe).effet(ennemi1,joueurFort);
        assertEquals(42, ennemi1.getPv()); //vérifie que le statut a bien été appliqué (56-((6+2)*1.5) = 47)
        ((Frappe)frappe).effet(ennemi2,joueurFort);
        assertEquals(ennemi2.getPv(), 43); // (55 - ((6+2)*1.5) = 43)
    }

        @Test 
    void testEffetJoueurAffaibli(){
        remplirListePersonnages();
        joueur.setAffaibli(true);
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(57, ennemi1.getPv()); // 60 - 4*0,75 = 60 - 3
        assertEquals(58, ennemi2.getPv()); // 61 - 3
        assertTrue(ennemi1.getVulnerable());
        assertTrue(ennemi2.getVulnerable());
    }

    @Test 
    void testEffetJoueurAffaibliAvecForce(){
        remplirListePersonnages();
        joueur.setAffaibli(true);
        joueur.setForce(2);
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(55, ennemi1.getPv()); // 60 - (4+2)*0,75 = 60 - (4,5 arrondi à 5)
        assertEquals(56, ennemi2.getPv()); // 61 - 5
        assertTrue(ennemi1.getVulnerable());
        assertTrue(ennemi2.getVulnerable());
    }

    @Test 
    void testEffetAmelioreJoueurAffaibli(){
        remplirListePersonnages();
        ((CoupDeTonnerre)coupDeTonnere).amelioration();
        joueur.setAffaibli(true);
        ((CoupDeTonnerre)coupDeTonnere).effet(listePersonnages);
        assertEquals(54, ennemi1.getPv()); // 60 - 8*0,75 = 60 - 6
        assertEquals(55, ennemi2.getPv()); // 61 - 6
    }
}