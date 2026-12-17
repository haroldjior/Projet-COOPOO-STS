/**
 * Représente un ennemi simple dans le jeu. Un ennemi simple est une sous-classe de la classe Ennemi,
 * avec des points de vie et des dégâts plus faibles que les ennemis élites et boss.
 * @author Acélie
 * @author Bélinda
 */

public class EnnemiSimple extends Ennemi { /** représente un ennemi simple,
    avec 50 PV et 10 de dégats */

    public EnnemiSimple() { /** construit un ennemi simple avec 50 PV et 10 de dégats */
    
        super(50, 10);

    }
}