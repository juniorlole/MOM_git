package be.ac.umons.sgl.mom.item;

import be.ac.umons.sgl.mom.mob.Mobile;

/**
 * this class represents an item that we can hold in a bag or in the hands in the game
 * @author nicolas, francois, ingrid, junior
 *
 */
public abstract class GameItem {
	
	/**
	 * the name of the item
	 */
	
	protected String name;
	
	/**
	 * the level required to use the item
	 */
	
	protected int level;
	
	/**
	 * the owner of the object
	 */
	//protected Mobile owner;
	
	/**
	 * the constructor of the GameItem object
	 * @param name
	 * the name we want to assign to the item
	 * @param level
	 * the level we want to assign to the item
	 */
	public GameItem(String name, int level) {
		this.name=name;
		this.level=level;
	}
	
	/**
	 * the name getter
	 * @return
	 * the current name of the item
	 */

	public String getName() {
		return name;
	}
	
	/**
	 * the name setter
	 * @param name
	 * the name we want to give to the item
	 */

	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * the level getter
	 * @return
	 * the current level of the item
	 */

	public int getLevel() {
		return level;
	}
	
	/**
	 * the level setter
	 * @param level
	 * the level we want to assign to the item
	 */

	public void setLevel(int level) {
		this.level = level;
	}
	
	/**
	 * this method is checking if 2 GameItem objects have the same level and the same name
	 * @param b
	 * the GameItem object we want to compare
	 * @return
	 * true if the objects have the same attributes
	 * false if the objects does not have the same attributes
	 */
	
	/*public boolean equals(GameItem b) {
		if(this.getName() == b.getName() && this.getLevel() == b.getLevel()) {
			return true;
		}
		return false;
	}
	public void addowner(Mobile mob) {// pour celui qui possede l'arme
		if(owner == null)
			this.owner = mob;
	}
	public void delowner(Mobile mob) { // quand l'arme est vide et que personne ne la possede
		owner = null;
	}*/

}
