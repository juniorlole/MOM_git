package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.item.OtherItem;

public class Pocket {
	public final int capacity = 3; // comme c'est final on ne peut pas les changer
	private OtherItem [] item;
	public Pocket() {
		item = new OtherItem[capacity];
	}
	public Pocket(OtherItem[] item) {
		if(item.length == capacity) {
			this.item = item;
		}
	}
	
	public boolean full() {
		boolean res = true;
		for(int i = 0;i <capacity;i++) {
			if(item[i]== null) {
				res = false;
				break;
			}
		}
		return res;
	}
	
	public boolean add(OtherItem itm) {
		boolean added = false;
		if(full() != true) {
			for(int i = 0;i < item.length;i++) {
				if(item[i] == null) {
					item[i] = itm;
					added = true;
					break;
				}
			}
		}
		return added;
	}
	public OtherItem drop(int i) {
		OtherItem itm = item[i];
		item[i] = null;
		return itm;
	}
	
	public OtherItem get(int i) {
		return item[i];
	}
}
