package be.ac.umons.sgl.mom.magic;

import be.ac.umons.sgl.mom.magic.EffectType;
import be.ac.umons.sgl.mom.magic.Spell;

/**
 * 
 * @author nicolas
 * this class represents the effect a Spell object can have when summoned
 * @see Spell
 */

public class Effect {
	
	/**
	 * the type of effect given by the enumeration EffectType
	 * @see EffectType
	 */
	
	private EffectType effectType;
	
	/**
	 * constructor of the class
	 * it creates a Effect object with a effectType as parameter
	 * @param effectType
	 * the type of effect that we want to assign to the spell
	 */
	
	public Effect(EffectType effectType) {
		this.setEffectType(effectType);
	}
	
	/**
	 * the effectType getter
	 * @return
	 * the current EffectType
	 */

	public EffectType getEffectType() {
		return effectType;
	}
	
	/**
	 * the effectType setter
	 * @param effectType
	 * the EffectType that we want to assign to the object
	 */

	public void setEffectType(EffectType effectType) {
		this.effectType = effectType;
	}

}
