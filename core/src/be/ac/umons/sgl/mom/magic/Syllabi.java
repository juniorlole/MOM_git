package be.ac.umons.sgl.mom.magic;

import be.ac.umons.sgl.mom.item.GameItem;

/** 
 * this class represents a Syllabi object
 * @author nicolas
 *
 */

public class Syllabi extends GameItem {

	private Spell availableSpell;

	/**
	 * the magical school of the syllabi
	 */
	
	private MagicalSchool magicalSchool;
	
	/**
	 * the constructor of the syllabi 
	 * @param name
	 * the name we want to give to the syllabi
	 * @param level
	 * the level we want to assign to the syllabi
	 * @param magicalSchool
	 * the magical school we want to assign to the syllabi
	 */

	public Syllabi(String name, int level, MagicalSchool magicalSchool, Spell availableSpell) {
		super(name, level);
		this.setMagicalSchool(magicalSchool);
		this.availableSpell = availableSpell;
	}
	
	/**
	 * MagicalSchool getter
	 * @return
	 * the current magicalSchool of the syllabi
	 */

	public MagicalSchool getMagicalSchool() {
		return magicalSchool;
	}
	
	/**
	 * MagicalSchool setter
	 * @param magicalSchool
	 * the MagicalSchool object we want to assign to the syllabi
	 */

	public void setMagicalSchool(MagicalSchool magicalSchool) {
		this.magicalSchool = magicalSchool;
	}

	public Spell getAvailableSpell() {
		return availableSpell;
	}

	public void setAvailableSpell(Spell availableSpell) {
		this.availableSpell = availableSpell;
	}
}
