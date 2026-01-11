package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class ThirdQuest extends Quest {

    private int currentEnemiesKilled;

    private int enemiesToKill = 10;

    private double currentLife = getPlayer().getCharact().getCurrentLife();

    public ThirdQuest(Friendly pnj, Player player) {
        super(pnj, player);
        this.setRequiredLevel(30);
        this.setXPreward(100); // might change
        this.setItemReward(new WeaponItem("Sword - emerald.png",35)); // might change
        this.setObjective("Kill 10 enemies without taking damage");
    }
}
