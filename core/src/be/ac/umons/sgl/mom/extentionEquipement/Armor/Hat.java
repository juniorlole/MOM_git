package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.extentionEquipement.Modification;

public class Hat extends Equipement{

	public Hat(int level) {
		super(level);
		this.name = "Hat";
		modif[0] = Modification.Defense;
		modif[1] = Modification.Life;
	}

}
