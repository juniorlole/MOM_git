package be.ac.umons.sgl.mom.mob;

import be.ac.umons.sgl.mom.item.*;
import be.ac.umons.sgl.mom.magic.Effect;
import be.ac.umons.sgl.mom.magic.EffectType;
import be.ac.umons.sgl.mom.magic.MagicalSchool;
import be.ac.umons.sgl.mom.magic.MagicalType;

public abstract class Mobile {

	protected boolean blindnessFlag = false;

	protected static final double cubic = Math.cbrt(1.30);
	
	protected Characteristic charact;
	protected String name;

	protected Effect currentEffect; // if the mobile has received a spell effect


	protected boolean immortalMode = false;

	public Mobile(String name) {

		this.name = name;
		this.setCurrentEffect(new Effect(EffectType.NO_EFFECT));
	}


	public Characteristic getCharact() {
		return charact;
	}

	public void setCharact(Characteristic charact) {
		this.charact = charact;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	


	public Effect getCurrentEffect() {
		return currentEffect;
	}

	public void setCurrentEffect(Effect currentEffect) {
		this.currentEffect = currentEffect;
	}

	public boolean isImmortalMode() {
		return immortalMode;
	}

	public void setImmortalMode(boolean immortalMode) {
		this.immortalMode = immortalMode;
	}

	public double getStrengthBetaConstant() {
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.BEEFY) {
			return Math.pow(cubic,3.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.ATHLETIC) {
			return Math.pow(cubic,1.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LOSER) {
			return Math.pow(cubic,-1.00);
		} else {
			return Math.pow(cubic,1.00);
		}
	}

	public double getAgilityBetaConstant() {
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.BEEFY) {
			return Math.pow(cubic,0.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.ATHLETIC) {
			return Math.pow(cubic,3.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LOSER) {
			return Math.pow(cubic,-1.00);
		} else {
			return Math.pow(cubic,1.00);
		}
	}

	public double getDefenseBetaConstant() {
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.BEEFY) {
			return Math.pow(cubic,1.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.ATHLETIC) {
			return Math.pow(cubic,0.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LOSER) {
			return Math.pow(cubic,-1.00);
		} else {
			return Math.pow(cubic,1.00);
		}
	}

	public double getIntelligenceBetaConstant() {

		// missing data

		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.BEEFY) {
			return Math.pow(cubic,1.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.ATHLETIC) {
			return Math.pow(cubic,1.00);
		}
		if(this.getCharact().getPhysicalTrait().getPhysicalType() == PhysicalType.LOSER) {
			return Math.pow(cubic,1.00);
		} else {
			return Math.pow(cubic,1.00);
		}
	}
	

	public double compareMagicalSchool(MagicalSchool s, MagicalSchool b) {
		if(s.getMagicalType() == b.getMagicalType()) {
			return -1.00;
		}
		if(s.getMagicalType() == MagicalType.GL) {
			if(b.getMagicalType() == MagicalType.SECU || b.getMagicalType() == MagicalType.NETWORKS) {
				return 2.00;
			} else {
				return 0.50;
			}
		}
		if(s.getMagicalType() == MagicalType.ALGO) {
			if(b.getMagicalType() == MagicalType.GL || b.getMagicalType() == MagicalType.NETWORKS) {
				return 2.00;
			} else {
				return 0.50;
			}
		}
		if(s.getMagicalType() == MagicalType.BDD) {
			if(b.getMagicalType() == MagicalType.ALGO || b.getMagicalType() == MagicalType.GL) {
				return 2.00;
			} else {
				return 0.50;
			}
		}
		if(s.getMagicalType() == MagicalType.SECU) {
			if(b.getMagicalType() == MagicalType.ALGO || b.getMagicalType() == MagicalType.BDD) {
				return 2.00;
			} else {
				return 0.50;
			}
		} else {
			if(b.getMagicalType() == MagicalType.BDD || b.getMagicalType() == MagicalType.SECU) {
				return 2.00;
			} else {
				return 0.50;
			}
		}
	}
	public double hitpoint(Mobile mob) {

		double strengthPC = this.getCharact().getStrength();
		double defenseNPC = mob.getCharact().getDefense();
		double agilityNPC = mob.getCharact().getAgility();

		double strengthBeta = this.getStrengthBetaConstant();
		double defenseBeta = mob.getDefenseBetaConstant();
		double agilityBeta = mob.getAgilityBetaConstant();

		double damage = (2.50 * strengthBeta * strengthPC)/((defenseBeta * defenseNPC)+((agilityBeta * agilityNPC)/(5.00)));
		return damage;
	}
	
	public double hitpoint(Mobile mob, WeaponItem wp) {

		double d = hitpoint(mob);
		double wphit = wp.point();
		return d*wphit; // les degats pour l'arme sont anormalement haut, j'ai retiré temporairement les degats liés a l'arme -Nicolas
	}

	public boolean isBlindnessFlag() {
		return blindnessFlag;
	}

	public void setBlindnessFlag(boolean blindnessFlag) {
		this.blindnessFlag = blindnessFlag;
	}
}
