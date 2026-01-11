package be.ac.umons.sgl.mom.extentionEquipement;

import be.ac.umons.sgl.mom.extentionEquipement.Armor.*;
import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.*;

public class Playequip extends Player { // pour l'extention il faut quele personnage soit capacble de porter des equipements qui modifient ces capacite alors c'est mieux que je
	private Armor equips;
	public Playequip(Characteristic charact, String name) {
		super(charact, name);
		equips = new Armor(this);
	}
	public Playequip(Characteristic charact,String name, Armor equip) {
		super(charact, name);
		equips = equip;
	}
	// modification des attaque en fonction des equipements
	public double hitFromPC(Enemy enemy) {
		double damage = 0;
		double enemyDodge = enemy.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1
		if(enemyDodge > missRate) {
			damage = 0; 
		} else {
			damage = hitpoint(enemy) * equips.resistance();
		}
		enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage);
		return damage;
	}
	
	public double hitFromPC(Enemy enemy,WeaponItem wp) {
		double damage = 0;
		double enemyDodge = enemy.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1
		if(enemyDodge > missRate) {
			damage = 0;
		} else {
			damage = hitpoint(enemy,wp) * equips.resistance();
		}
		enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage);
		return damage;
	}
	
	/*public void magicHitFromPlayer(Enemy enemy, Spell s) { // must be tested
		double missRate = Math.random();
		if(!(this.hasItem(s.getSyllabiRequired()))) {
			// spell cannot be invoked because the player doesn't have the syllabi
			// must display something to the screen
		} else {
			if(missRate < 0.10) {
				// spell missed
				// must display something on the screen
			} else {
				double power = s.getPower();
			
				double intelligencePlayer = this.getCharact().getIntelligence();
				double defenseEnemy = enemy.getCharact().getDefense();
				double agilityEnemy = enemy.getCharact().getAgility();
			
				double intelligenceBeta = this.getIntelligenceBetaConstant();
				double defenseBeta = enemy.getDefenseBetaConstant();
				double agilityBeta = enemy.getAgilityBetaConstant();
			
				MagicalSchool sms = s.getSyllabiRequired().getMagicalSchool();
				MagicalSchool bms = enemy.getCharact().getMagicalSchool();
			
				double n = this.compareMagicalSchool(sms,bms);
			
				double damage = (2.50 * intelligenceBeta * intelligencePlayer)/((defenseBeta * defenseEnemy) + ((agilityBeta * agilityEnemy)/(5.00))) 
						* ((power+40.00)/40.00) 
						* n;
				
				enemy.getCharact().setCurrentLife(enemy.getCharact().getCurrentLife() - damage); // substracting the damage to the attacked npc
				if(s.getEffect() != null) {
					enemy.setCurrentEffect(s.getEffect());
				}
			}
		}
	}*/
	
	
}
