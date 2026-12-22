/**
 * Représente un ennemi simple dans le jeu. Un ennemi simple est une sous-classe de la classe Ennemi,
 * avec des points de vie et des dégâts plus faibles que les ennemis élites et boss.
 * 50 PV et 18 dégâts
 * @author Acélie
 * @author Bélinda
 */
public class EnnemiSimple extends Ennemi { 

    public EnnemiSimple() { 
        super(50, 10);
    }
}