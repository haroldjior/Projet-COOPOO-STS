import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReposTest {
    
    Repos repos = new Repos();
    Joueur joueur = new Joueur();

    @Test
    void testRecuperartionPartielle(){
    //le joueur a subi plus de 20 dégats
    joueur.setPv(45);
    repos.gainVie(joueur);
    assertEquals(65, joueur.pv);
    }

    @Test
    void testRecuperationTotale(){
        //le joueur a subi moins de 20 dégats
        joueur.setPv(75);
        repos.gainVie(joueur);
        assertEquals(80, joueur.pv);
    }

}