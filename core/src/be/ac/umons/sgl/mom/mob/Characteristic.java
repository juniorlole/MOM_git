package be.ac.umons.sgl.mom.mob;

import be.ac.umons.sgl.mom.magic.MagicalSchool;

import java.lang.Math;

/**
 * class representing all the characteristic of a player or an enemy, certain attributes may be null for certain type of mobile
 */

public class Characteristic {

	/**
	 *  the physical trait, may be beefy, athletic, loser or lambda
	 */

	private PhysicalTrait physicalTrait;

	/**
	 * the strength value, it determines the max life
	 */

	private double strength;

	/**
	 * the agility value, it determines the speed, the dodge and the cooldown
	 */

	private double agility;

	/**
	 * the defense value
	 */

	private double defense;

	/**
	 * the intelligence value, it determines the MP max, the MP regeneration and the MP cooldown (MP = Magical points)
	 */

	private double intelligence;

	/**
	 * the magical school, it influences the magicalHit()
	 */

	private MagicalSchool magicalSchool;

	/**
	 * the current life value, if it is equal to or less than 0, the mobile dies
	 */

	private double currentLife;
	private double currentMP;

	private int level;

	/**
	 * constructor
	 * @param physicalTrait
	 * @param level
	 */

	public Characteristic(PhysicalTrait physicalTrait,MagicalSchool magicalSchool, int level) {
		this.physicalTrait = physicalTrait;
		this.magicalSchool = magicalSchool;
		this.level=level;
	}

	/**
	 * triggered if a Player instance is created, it computes the basic stats and puts the current life to the maximum
	 */

	public void computeBasicStat() {
		if(this.physicalTrait.physicalType == PhysicalType.BEEFY) {
			this.setStrength(8.00);
			this.setAgility(5.00);
			this.setDefense(6.00);
			this.setIntelligence(4.00);
		}
		if(this.physicalTrait.physicalType == PhysicalType.ATHLETIC) {
			this.setStrength(6.00);
			this.setAgility(8.00);
			this.setDefense(5.00);
			this.setIntelligence(4.00);
		}
		if(this.physicalTrait.physicalType == PhysicalType.LOSER) {
			this.setStrength(4.00);
			this.setAgility(4.00);
			this.setDefense(4.00);
			this.setIntelligence(3.00);
		}
		if(this.physicalTrait.physicalType == PhysicalType.LAMBDA) {
			this.setStrength(6.00);
			this.setAgility(6.00);
			this.setDefense(6.00);
			this.setIntelligence(6.00);
		}

		this.setCurrentLife(this.getMaxLife());
		this.setCurrentMP(this.getMPmax());
	}

	/**
	 * Triggered if a Enemy instance is created, it computes the basic stats with given points
	 * and puts the current life to the maximum
	 * @param points the points given by the level of the Enemy, points are worth 3 times the level
	 */
		
	public void computeWithPoints(int points) { 

		if(physicalTrait.physicalType == PhysicalType.BEEFY) {
			this.setStrength(points*(55.00/100.00));
			this.setAgility(points*(10.00/100.00));
			this.setDefense(points*(15.00/100.00));
			this.setIntelligence(points*(20.00/100.00));
		}
		if(physicalTrait.physicalType == PhysicalType.ATHLETIC) {
			this.setStrength(points*(15.00/100.00));
			this.setAgility(points*(55.00/100.00));
			this.setDefense(points*(10.00/100.00));
			this.setIntelligence(points*(20.00/100.00));
		}
		if(physicalTrait.physicalType == PhysicalType.LOSER) {
			this.setStrength(points*(25.00/100.00));
			this.setAgility(points*(25.00/100.00));
			this.setDefense(points*(25.00/100.00));
			this.setIntelligence(points*(25.00/100.00));
		}
		if(physicalTrait.physicalType == PhysicalType.LAMBDA) {
			this.setStrength(points*(25.00/100.00));
			this.setAgility(points*(25.00/100.00));
			this.setDefense(points*(25.00/100.00));
			this.setIntelligence(points*(25.00/100.00));
		}

		this.setCurrentLife(this.getMaxLife());
	}
	
	public PhysicalTrait getPhysicalTrait() {
		return physicalTrait;
	}

	public void setPhysicalTrait(PhysicalTrait physicalTrait) {
		this.physicalTrait = physicalTrait;
	}

	public double getStrength() {
		return strength;
	}

	public void setStrength(double strength) {
		this.strength = strength;
	}

	public double getAgility() {
		return agility;
	}

	public void setAgility(double d) {
		this.agility = d;
	}

	public double getDefense() {
		return defense;
	}

	public void setDefense(double defense) {
		this.defense = defense;
	}

	public double getMaxLife() {
		return this.strength*20.00;
	}
	
	public double getCurrentLife() {
		return currentLife;
	}

	public void setCurrentLife(double currentLife) {
		this.currentLife = currentLife;
	}

	public double getSpeed() {
		return 2.00 + (this.agility/20.00);
	}

	public double getCoolDown() {
		double cd = 1.50 - (this.agility/40.00);
		if(cd < 0.00) {
			return 0.00;
		} else {
			return cd;
		}
	}

	public double getDodge() {
		return Math.min((this.agility/100.00),0.75);
	}
	
	public double getIntelligence() {
		return intelligence;
	}

	public void setIntelligence(double intelligence) {
		this.intelligence = intelligence;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public double getCurrentMP() {
		return currentMP;
	}

	public void setCurrentMP(double currentMP) {
		this.currentMP = currentMP;
	}
	
	public double getMPmax() {
		return this.intelligence*10.00;
	}
	
	public double getMPregen() {
		return 10.00 + (this.intelligence/4.00);
	}

	public double getMPcooldown() {
		return 0.50 + (this.intelligence/40.00);
	}

	public MagicalSchool getMagicalSchool() {
		return magicalSchool;
	}

	public void setMagicalSchool(MagicalSchool magicalSchool) {
		this.magicalSchool = magicalSchool;
	}
}
