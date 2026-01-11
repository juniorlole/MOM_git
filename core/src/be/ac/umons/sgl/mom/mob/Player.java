package be.ac.umons.sgl.mom.mob;

import be.ac.umons.sgl.mom.item.*;
import be.ac.umons.sgl.mom.magic.*;

/**
 * the player class computing stats and other logical things
 */

public class Player extends Mobile {

	/**
	 * the current xp points of the player, if it is greater than or equal to the
	 * xp bar, the current level will be incremented and the current xp will be set to 0
	 * the player can gain experience if he finishes a quest or if he kills an enemy
	 */

	protected double currentXPpoints; // modified if the player kills a npc or finishes a quest

	/**
	 * the handItem represents a array containing GameItem object that the player can take without a bag
	 */

	protected Bag bag;

	protected SpellInventory spellInventory;

	public Player(Characteristic charact, String name) {
		super(name);
		charact.computeBasicStat();
		this.setCharact(charact);
		bag = new Bag(40);
		this.spellInventory = new SpellInventory();
	}
	
	public double getCurrentXPpoints() {
		return currentXPpoints;
	}

	public void setCurrentXPpoints(double currentXPpoints) {
		this.currentXPpoints = currentXPpoints;
	}


	/**
	 *
	 * @param lv the current level of the player
	 * @return
	 * the XP bar that the player must reach to increase the level
	 */
	
	public double computeXPbar(int lv) { // must be tested
		if(lv <= 1) {
			return 750.00;
		} else {
			return computeXPbar(lv - 1) + 1000.00 * Math.pow(1.10,lv - 1);
		}
	}

	/**
	 * this method compues the XP bar with the current level of the player
	 * @return
	 * the XP bar that the player must exceed to increase the level
	 */
	public double getXPbar() {
		return this.computeXPbar(this.getCharact().getLevel());
	}

	/**
	 * representing a magical hit from a player, it can lower the target life, cause effect or miss
	 * @param enemy
	 * the target
	 * @param s the Spell object used as weapon
	 */

	public void magicHitFromEnemy(Enemy enemy, Syllabi syllabi, Spell s) {
		double missRate = Math.random();
		if(missRate < 0.10) {
			// spell cannot be invoked because the player doesn't have the syllabi
		} else {

			double power = s.getPower();

			double intelligenceEnemy = this.getCharact().getIntelligence();
			double defensePlayer = enemy.getCharact().getDefense();
			double agilityPlayer = enemy.getCharact().getAgility();

			double intelligenceBeta = this.getIntelligenceBetaConstant();
			double defenseBeta = enemy.getDefenseBetaConstant();
			double agilityBeta = enemy.getAgilityBetaConstant();

			MagicalSchool sms = syllabi.getMagicalSchool();
			MagicalSchool bms = enemy.getCharact().getMagicalSchool();

			double n = this.compareMagicalSchool(sms,bms);

			double damage = (2.50 * intelligenceBeta * intelligenceEnemy)/((defenseBeta * defensePlayer) + ((agilityBeta * agilityPlayer)/(5.00)))
					* ((power+40.00)/40.00)
					* n;

			enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage); // substracting the damage to the attacked npc
			if(s.getEffect().getEffectType() != EffectType.NO_EFFECT) {
				Effect effect = s.getEffect();
				if(effect.getEffectType() == EffectType.POISON ||
						effect.getEffectType() == EffectType.SLOWNESS ||
						effect.getEffectType() == EffectType.APOTHEOSIS ||
						effect.getEffectType() == EffectType.BLINDNESS) {

					enemy.setCurrentEffect(s.getEffect());
				} else { // SACRIFICE
					double random = Math.random();
					if(random < 0.25) { // the sacrifice works
						enemy.getCharact().setCurrentLife(0.00);
					}
				}
			}
		}
		this.getCharact().setCurrentMP(this.getCharact().getCurrentMP() - s.getCost());
	}

	/**
	 * this method show the current study section of the player
	 * @return
	 */
	
	public Bloc getSection() {
		if((this.getCharact().getLevel() >= 1) && (this.getCharact().getLevel() <= 8)) {
			return Bloc.BA1;
		}
		if((this.getCharact().getLevel() >= 8) && (this.getCharact().getLevel() <= 11)) { 
			return Bloc.BA2;
		}
		if((this.getCharact().getLevel() >= 12) && (this.getCharact().getLevel() <= 19)) {
			return Bloc.BA3;
		}
		if((this.getCharact().getLevel() >= 20) && (this.getCharact().getLevel() <= 24)) {
			return Bloc.MA1;
		} else {
			return Bloc.MA2;
		}
	}
	/**
	 * this method represent the hit without the weapon
	 * @param enemy
	 * @return the damage
	 */
	public double hitFromPC(Enemy enemy) { // attack without weapon
		double damage = 0;
		double enemyDodge = enemy.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1
		if(enemyDodge > missRate) {
			damage = 0; 
		} else {
			damage = hitpoint(enemy);
		}
		enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage);
		return damage;
	}
	/**
	 * this method represent a classic hit, it can be missed or make damages to the target
	 * @param enemy
	 * the target
	 * @param wp
	 * the weapon used to make damage
	 */
	
	public double hitFromPC(Enemy enemy, WeaponItem wp) {
		double damage = 0;
		double enemyDodge = enemy.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1
		if(this.blindnessFlag == true) {
			if(missRate > 0.5) {
				damage = 0;
			} else {
				damage = hitpoint(enemy,wp);
			}
		} else {
			if (enemyDodge > missRate) {
				damage = 0;
				// hit missed
			} else {
				damage = hitpoint(enemy, wp);
			}
		}
		enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage);
		return damage;
	}

	public Bag getBag() {
		return bag;
	}
}
