/** @author Acélie */
/** énumération avec les différents types d'action qu'un ennemi peut effectuer*/
public enum Action {
  ATTAQUE, /** action offensive infligeant des dégats au joueur */
  DEFENSE, /** action défensive ajoutant des points de bouclier à l'ennemi */
  BONUS, /** action infligeant des dégats augmentés au joueur */
  MALUS, /** action appliquant un effet négatif : soit affaibli soit vulnérable, au joueur */
}