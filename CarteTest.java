//Ilan
import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class CarteTest {

    
    @Test
    void testChoixCarte() {
        List<Carte> listeCarte = new ArrayList<>();
        Carte frappe = new Frappe();
        Carte defense = new Defense();
        listeCarte.add(frappe);
        listeCarte.add(defense);

        Carte carteChoisie = new Carte();
        carteChoisie = carteChoisie.choixCarte(listeCarte, "action", 1);

        assertEquals(frappe.getID(), carteChoisie.getID());
        
        carteChoisie = carteChoisie.choixCarte(listeCarte, "action", 2);
        
        assertEquals(defense.getID(), carteChoisie.getID());
    }

}
