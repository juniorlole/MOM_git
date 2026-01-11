package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.item.WeaponItem;
import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class FinalQuest extends Quest {


    public FinalQuest(Friendly pnj, Player player) {
        super(pnj, player);
        this.setRequiredLevel(40);
        this.setXPreward(100); // might change
        this.setItemReward(new WeaponItem("Sword - diamond.png",45)); // might change
        this.setObjective("Find a level 40 healing potion for the professor");
    }
}
