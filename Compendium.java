/**
 * @author Acélie et Thomas
 * Permet de créer un compendium qui contient toutes les cartes du jeu
 */

import java.util.ArrayList;
import java.util.List;

/**
 * Constructeur de la classe Compendium
 * Permet de créer un compendium qui contient toutes les cartes du jeu
 */
class Compendium {
    private static List<Carte> cartes; /** répertoire de l'ensemble des cartes du jeu,
 *  elle permet de stocker les cartes pour la boutique ou les récompenses */

    Compendium() { /** construit un compendium initialisant la liste des cartes */
        cartes = new ArrayList<>();
        genererCompendium(cartes);       
    }

    public static List<Carte> getCartes() { /** retourne la liste des cartes enregistrées dans le compendium*/
        return cartes;
    }

/**
 * Permet de générer le compendium en instanciant toutes les cartes du jeu et en les ajoutant à la liste fournie
 * @param cartes
 * @author Ilan GUERIZEC
 */
    public static void genererCompendium(List<Carte> cartes) { /** instancie les cartes du jeu et les ajoute a la liste fournie */
        Carte musculation = new Musculation();
        cartes.add(musculation);
        Carte blindage = new Blindage();
        cartes.add(blindage);
        Carte frappeDouble = new FrappeDouble();
        cartes.add(frappeDouble);
        Carte protection = new Protection();
        cartes.add(protection);
        Carte remplacement = new Remplacement();
        cartes.add(remplacement);
        Carte percee = new Percee();
        cartes.add(percee);
        Carte coupDeTonnerre = new CoupDeTonnerre();
        cartes.add(coupDeTonnerre);
        Carte vulnerabilite = new Vulnerabilite();
        cartes.add(vulnerabilite);
        Carte affaiblissement = new Affaiblissement();
        cartes.add(affaiblissement);
        Carte avance = new Avancee();
        cartes.add(avance);
    }
}