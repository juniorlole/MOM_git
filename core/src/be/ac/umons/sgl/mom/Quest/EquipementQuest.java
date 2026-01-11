package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class EquipementQuest extends Quest {

    // j'ai simplifie beaucoup de truc inutiles dans les classes Quest -Nicolas

    public EquipementQuest(Friendly pnj, Player player) {
        super(pnj, player);
        this.setObjective("Find and kill the thief");
    }
}