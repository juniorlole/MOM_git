package be.ac.umons.sgl.mom.item;

import java.util.ArrayList;

/**
 * 
 * @author nicolas
 * 
 * this class represents the bag object 
 * a Mobile object can hold a bag who will be store in the attribute 'bag'
 * 
 * @see be.ac.umons.sgl.mom.mob.Mobile
 *
 */

public class Bag {
	
	/**
	 * The number of GameItem a bag can store
	 */
	
	protected int capacity; // nombre d'item que le sac peut recevoir
	
	/**
	 * The array that will store the array
	 */
	
	protected GameItem[] bagArray;
	
	/**
	 * the bag constructor
	 * it creates the bag object with the capacity as parameter
	 * @param 
	 * capacity the size of the bag
	 */

	protected GameItem[] inventory;

	protected boolean isInventoryChanged = false;
	protected boolean isBagChanged = false;
	
	public Bag(int capacity) {
		this.capacity = capacity;
		this.bagArray = new GameItem[capacity];
		inventory = new GameItem[4];
	}
	
	/**
	 * the capacity getter
	 * @return 
	 * the capacity attribute of the bag object
	 */

	public int getCapacity() {
		return capacity;
	}
	
	/**
	 * the capacity setter
	 * @param capacity 
	 * the int capacity we want to set
	 */

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	
	/**
	 * the bagArray getter
	 * @return
	 * the array attribute of the bag object
	 */

	public GameItem[] getBagArray() {
		return bagArray;
	}
	
	/**
	 * the bagArray setter
	 * @param bagArray
	 * the GameItem array we want to set 
	 */

	public void setBagArray(GameItem[] bagArray) {
		this.bagArray = bagArray;
	}
	
	/**
	 * this method is checking if the bag id full of GameItem object
	 * @return
	 * true if the bag is full
	 * false if the bag is not full
	 */
	
	public boolean isBagFull() {
		for(int i = 0; i < bagArray.length; i++){
			if(bagArray[i] == null){
				return false;
			}
		}
		return true;
	}
	
	/**
	 * this method add a GameItem object in the bag
	 * @param item
	 * the GameItem object we want to add to the bag
	 */
	
	public boolean addItemToBag(GameItem item) {
		if(!(isBagFull())){
			for(int i = 0; i < bagArray.length; i++){
				if(bagArray[i] == null){
					bagArray[i] = item;
					isBagChanged = true;
					return true;
				}
			}
		}
		return false;
	}

	public boolean inventoryIsFull(){
		for(int i = 0; i < inventory.length; i++){
			if(inventory[i] == null){
				return false;
			}
		}
		return true;
	}

	public boolean addItemToInventary(GameItem item){
		if(!(inventoryIsFull())){
			for(int i = 0; i < inventory.length; i++){
				if(inventory[i] == null){
					inventory[i] = item;
					return true;
				}
			}
		}
		return false;
	}

	public boolean addObject(GameItem item){
		if(addItemToInventary(item)){
			isInventoryChanged = true;
			return true;
		}
		return addItemToBag(item);
	}

	public GameItem[] getInventory() {
		return inventory;
	}

	public boolean isInventoryChanged() {
		return isInventoryChanged;
	}

	public void setInventoryChanged(boolean changed) {
		isInventoryChanged = changed;
	}

	public boolean isBagChanged() {
		return isBagChanged;
	}

	public void setBagChanged(boolean bagChanged) {
		isBagChanged = bagChanged;
	}
}
