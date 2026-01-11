package be.ac.umons.sgl.mom.magic;

/**
 * this class represents a spell item we can use to make damages or effects
 * @author nicolas
 *
 */

public class Spell {

	private final int level;

	private String name;

	private double cost;
	
	/**
	 * the power of the spell
	 */
	
	private double power;
	
	/**
	 * the effect that the spell can give in addition to doing power
	 * if a spell doesn't have effect, this attribute is null
	 */
	
	private Effect effect;
	
	/**
	 * constructor of the spell
	 * @param name 
	 * the name of the spell we want to give to the spell
	 * @param level 
	 * the level required to use the spell
	 * @param power 
	 * the power we want to assign to the spell
	 * @param effect
	 * the effect we want to add in addition to doing damage
	 */

	public Spell(String name, int level, double power, Effect effect, double cost) {
		this.name = name;
		this.power = power;
		this.level = level;
		this.cost = cost;
		this.setEffect(effect);
	}
	
	/**
	 * the power getter
	 * @return
	 * the current power of the spell
	 */

	public double getPower() {
		return power;
	}
	
	/**
	 * the power setter
	 * @param power
	 * the power we want to assign to the spell
	 */

	public void setPower(double power) {
		this.power = power;
	}
	
	/**
	 * the effect getter
	 * @return
	 * the current effect of the spell
	 */

	public Effect getEffect() {
		return effect;
	}
	
	/**
	 * the effect setter
	 * @param effect
	 * the effect we want to assign to the spell
	 */

	public void setEffect(Effect effect) {
		this.effect = effect;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}
}
