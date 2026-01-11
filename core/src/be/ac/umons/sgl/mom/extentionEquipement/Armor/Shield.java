package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.extentionEquipement.Hit;
import be.ac.umons.sgl.mom.extentionEquipement.Modification;

public class Shield extends Equipement implements Hit {
	
	public Shield(int level) {
		super(level);
		this.name = "Shield";
		setmaxhit();
		modif[0]=Modification.Defense;
		modif[1] = Modification.Defense;
	}
	
	public int getmaxhit() {
		return maxhit;
	}
	
	public void reducehit() {// pour les equipements qui recoivent des coups
		maxhit--;
	}
	
	public void setmaxhit() { // le nombre de coups a donner et a recevoir
		this.maxhit = level * hitmult;
	}
	
}
