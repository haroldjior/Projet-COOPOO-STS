// Acélie
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AvanceeTest {


    @Test
    void testConstructeur() {
        Avancee avancee = new Avancee();

        assertEquals(10, avancee.getDegats());
        assertEquals(10, avancee.getBouclier());
        assertEquals(TypeCarte.ATTAQUE, avancee.getTypeCarte());
        assertEquals(2, avancee.getEnergie());
        assertFalse(avancee.getAmelioree());
    }

    @Test
    void testAmelioration() {
        Avancee avancee = new Avancee();
        avancee.amelioration();

        assertEquals(15, avancee.getDegats());
        assertEquals(15, avancee.getBouclier());
        assertTrue(avancee.getAmelioree());
    }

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

    @Test
    void testEffetAvecAmelioration() {
        Avancee avancee = new Avancee();
        avancee.amelioration();

        Joueur joueur = new Joueur(); // déjà 5 de bouclier et 3 de dextérité
        joueur.setBouclier(5);
        joueur.setDexterite(3);
        Ennemi ennemi = new Ennemi(50,10); // 50 PV
        List<Personnage> personnages = new ArrayList<>();
        personnages.add(joueur);
        personnages.add(ennemi);
        avancee.effet(personnages,1);
        assertEquals(35, ennemi.getPv());
        assertEquals(23, joueur.getBouclier());
    }

    @Test
    void testToString() {
        Avancee avancee = new Avancee();
        String texteBase = avancee.toString();
        assertTrue(texteBase.contains("Avancee"));
        assertTrue(texteBase.contains("10"));

        avancee.amelioration();
        String texteAmeliore = avancee.toString();
        assertTrue(texteAmeliore.contains("15"));
    }
}
