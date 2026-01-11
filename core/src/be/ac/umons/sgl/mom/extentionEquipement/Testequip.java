package be.ac.umons.sgl.mom.extentionEquipement;

import be.ac.umons.sgl.mom.extentionEquipement.Armor.*;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;
import be.ac.umons.sgl.mom.mob.*;

public class Testequip {
	public static void main(String[] agrs) {
		Characteristic c = new Characteristic(new PhysicalTrait(PhysicalType.LAMBDA), new MagicalSchool(MagicalType.ALGO),1);
		Player p = new Player(c,"Junior");
		Armor armor = new Armor(p);
		System.out.println("defense = "+p.getCharact().getDefense());
		Hat hat = new Hat(1);
		armor.addHat(hat);
		System.out.println("defense = "+p.getCharact().getDefense());
		System.out.println("\n"+armor.delHat());
		System.out.println("defense = "+p.getCharact().getDefense());
		System.out.println("les resultat montrent que ca marche");
	}
}
