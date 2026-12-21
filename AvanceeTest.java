// Acélie et Marc
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AvanceeTest {

    //Acélie
    @Test
    void testConstructeur() {
        Avancee avancee = new Avancee();

        assertEquals(10, avancee.getDegats());
        assertEquals(10, avancee.getBouclier());
        assertEquals(TypeCarte.ATTAQUE, avancee.getTypeCarte());
        assertEquals(2, avancee.getEnergie());
        assertFalse(avancee.getAmelioree());
    }

    //Acélie
    @Test
    void testAmelioration() {
        Avancee avancee = new Avancee();
        avancee.amelioration();

        assertEquals(15, avancee.getDegats());
        assertEquals(15, avancee.getBouclier());
        assertTrue(avancee.getAmelioree());
    }

    //Acélie
    @Test
    void testEffetSansAmelioration() {
        Avancee avancee = new Avancee();
        Joueur joueur = new Joueur();
        joueur.setDexterite(2);
        Ennemi ennemi = new Ennemi(50,10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur); //ajout en position 0
        personnages.add(ennemi); //ajout en position 1
        avancee.effet(personnages,1);
        assertEquals(40, ennemi.getPv());
        assertEquals(12, joueur.getBouclier());
    }

    //Acélie
    @Test
    void testEffetAvecAmelioration() {
        Avancee avancee = new Avancee();
        avancee.amelioration();

        Joueur joueur = new Joueur();
        joueur.setBouclier(5);
        joueur.setDexterite(3);
        Ennemi ennemi = new Ennemi(50,10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);
        avancee.effet(personnages,1);
        assertEquals(35, ennemi.getPv());
        assertEquals(23, joueur.getBouclier());
    }

    //Acélie
    @Test
    void testEffetAvecForce() {
        Avancee avancee = new Avancee();
        Joueur joueur = new Joueur();
        joueur.setForce(2);
        Ennemi ennemi = new Ennemi(50,10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);
        avancee.effet(personnages,1);
        assertEquals(38, ennemi.getPv()); // 50 - (10 + 2)
    }

    //Marc
    @Test
    void testEffetJoueurAffaibli() {
        Avancee avancee = new Avancee();
        Joueur joueur = new Joueur();
        joueur.setAffaibli(true);
        Ennemi ennemi = new Ennemi(50,10);
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);

        // Affaibli sans force : 10 * 0,75 = 7,5 arrondi au supérieur à 8
        avancee.effet(personnages,1);
        assertEquals(42, ennemi.getPv()); // 50 - 8
        assertEquals(10, joueur.getBouclier()); // le bouclier n'est pas réduit

        // Affaibli avec 2 de force : (10 + 2) * 0,75 = 9
        joueur.setForce(2);
        avancee.effet(personnages,1);
        assertEquals(33, ennemi.getPv()); // 42 - 9

        // Version améliorée, affaibli avec 1 de force : (15 + 1) * 0,75 = 12
        avancee.amelioration();
        joueur.setForce(1);
        avancee.effet(personnages,1);
        assertEquals(21, ennemi.getPv()); // 33 - 12
    }

    //Marc
    @Test
    void testToString() {
        Avancee avancee = new Avancee();
        String texteBase = avancee.toString();
        assertTrue(texteBase.contains("AVANCEE"));
        assertTrue(texteBase.contains("10"));

        avancee.amelioration();
        String texteAmeliore = avancee.toString();
        assertTrue(texteAmeliore.contains("15"));
    }
}