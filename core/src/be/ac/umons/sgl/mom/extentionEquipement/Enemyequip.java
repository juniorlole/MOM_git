package be.ac.umons.sgl.mom.extentionEquipement;

import be.ac.umons.sgl.mom.extentionEquipement.Armor.Armor;
import be.ac.umons.sgl.mom.magic.*;
import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.Characteristic;
import be.ac.umons.sgl.mom.mob.Enemy;
import be.ac.umons.sgl.mom.mob.Player;

public class Enemyequip extends Enemy {
	private Armor equips;
	public Enemyequip(Characteristic charact,String name, Armor equip) {
		super(charact, name);
		equips = equip;
	}
	public Enemyequip(Characteristic charact, String name) {
		super(charact, name);
		equips = new Armor(this);
	}
	
	public void hitFromEnemy(Player player) { // must be tested
		WeaponItem created = new WeaponItem("EnemyWeapon",player.getCharact().getLevel());
		double damage = 0;
		double enemyDodge = player.getCharact().getDodge();
		double missRate = Math.random(); // double between 0 and 1
		if(enemyDodge > missRate) {
			damage = 0;
			// hit missed
		} else {
			damage = hitpoint(player,created)* equips.resistance();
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

}
