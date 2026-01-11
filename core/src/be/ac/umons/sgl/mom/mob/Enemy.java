package be.ac.umons.sgl.mom.mob;

import be.ac.umons.sgl.mom.magic.*;
import be.ac.umons.sgl.mom.item.WeaponItem;

public class Enemy extends Mobile {
	
	public Enemy(Characteristic charact, String name) {
		super(name);
		int points = 3*charact.getLevel();
		charact.computeWithPoints(points); // we distribute the points automatically for the Enemy
		this.setCharact(charact);
	}
	
	public void hitFromEnemy(Player player) {
		WeaponItem created = new WeaponItem("EnemyWeapon",player.getCharact().getLevel());
		double damage = 0;
		double enemyDodge = player.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1

		if(this.blindnessFlag == true) {
			if(missRate > 0.5) {
				damage = 0;
			} else {
				damage = hitpoint(player,created);
			}
		} else {
			if (enemyDodge > missRate) {
				damage = 0;
				// hit missed
			} else {
				damage = hitpoint(player, created);
			}
		}
		player.getCharact().setCurrentLife(player.getCharact().getCurrentLife() - damage);
	}
	
	public void magicHitFromEnemy(Player player, Syllabi syllabi, Spell s) {
		double missRate = Math.random();
		if(missRate < 0.10) {
			// spell cannot be invoked because the player doesn't have the syllabi
		} else {
			
			double power = s.getPower();
			
			double intelligenceEnemy = this.getCharact().getIntelligence();
			double defensePlayer = player.getCharact().getDefense();
			double agilityPlayer = player.getCharact().getAgility();
			
			double intelligenceBeta = this.getIntelligenceBetaConstant();
			double defenseBeta = player.getDefenseBetaConstant();
			double agilityBeta = player.getAgilityBetaConstant();
			
			MagicalSchool sms = syllabi.getMagicalSchool();
			MagicalSchool bms = player.getCharact().getMagicalSchool();
			
			double n = this.compareMagicalSchool(sms,bms);
				
			double damage = (2.50 * intelligenceBeta * intelligenceEnemy)/((defenseBeta * defensePlayer) + ((agilityBeta * agilityPlayer)/(5.00)))
					* ((power+40.00)/40.00) 
					* n;
				
			player.getCharact().setCurrentLife(player.getCharact().getCurrentLife() - damage); // substracting the damage to the attacked npc
			if(s.getEffect().getEffectType() != EffectType.NO_EFFECT) {
				Effect effect = s.getEffect();
				if(effect.getEffectType() == EffectType.POISON ||
						effect.getEffectType() == EffectType.SLOWNESS ||
						effect.getEffectType() == EffectType.APOTHEOSIS ||
						effect.getEffectType() == EffectType.BLINDNESS) {

					player.setCurrentEffect(s.getEffect());
				} else { // SACRIFICE
					double random = Math.random();
					if(random < 0.25) { // the sacrifice works
						player.getCharact().setCurrentLife(0.00);
					}
				}
			}
		}
		this.getCharact().setCurrentMP(this.getCharact().getCurrentMP() - s.getCost());
	}
	
	public double getXPreward(Player player) { // must be tested
		int pclv = player.getCharact().getLevel();
		int npclv = this.getCharact().getLevel();
		double num = player.computeXPbar(pclv + 1) - player.computeXPbar(pclv);
		double den = 3.00 * ((double) pclv/(double) npclv);
		return num/den;
	}



}
