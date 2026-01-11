package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class InitialQuest extends Quest {

    private int currentEnemiesKilled;

    private int enemiesToKill = 10;

    public InitialQuest(Friendly pnj, Player player) {
        super(pnj, player);
        this.setRequiredLevel(0);
        this.setXPreward(100); // might change
        this.setItemReward(new WeaponItem("Sword - iron.png",5)); // might change
        this.setObjective("Kill 10 enemies");
    }
}
