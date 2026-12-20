/** @author Acélie */
/** énumération avec les différents types d'action qu'un ennemi peut effectuer*/
public enum Action {
  ATTAQUE, /** action offensive infligeant des dégats au joueur */
  DEFENSE, /** action défensive ajoutant des points de bouclier à l'ennemi */
  BONUS, /** action augmentant la force de l'ennemi */
  MALUS, /** action appliquant un effet négatif : soit affaibli soit vulnérable, au joueur */
}