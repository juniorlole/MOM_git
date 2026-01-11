package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.extentionEquipement.Modification;
import be.ac.umons.sgl.mom.extentionEquipement.Time;
import be.ac.umons.sgl.mom.item.GameItem;

public class Shoes extends Equipement implements Time{

	public Shoes() {
		super(1);
		this.name = "Shoes";
		setmaxtime();
		modif[0] = Modification.Agility;
		modif[1] = Modification.Agility;
	}

	@Override
	public void setmaxtime() {
		this.maxtime = level*timemult;
	}

	@Override
	public int getmaxtime() {
		return this.maxtime;
	}
	
}
