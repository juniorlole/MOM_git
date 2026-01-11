package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.Entities.GraphicItem;
import be.ac.umons.sgl.mom.item.GameItem;
import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class Quest {

    private boolean isFinished;

    private Friendly pnj;

    private Player player;

    private int requiredLevel;

    private double XPreward;

    private GameItem itemReward;

    private String objective;

    public Quest(Friendly pnj, Player player) {

        this.player = player;
        this.pnj = pnj;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }

    public Friendly getPnj() {
        return pnj;
    }

    public void setPnj(Friendly pnj) {
        this.pnj = pnj;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public double getXPreward() {
        return XPreward;
    }

    public void setXPreward(double XPreward) {
        this.XPreward = XPreward;
    }

    public int getRequiredLevel() {
        return requiredLevel;
    }

    public void setRequiredLevel(int requiredLevel) {
        this.requiredLevel = requiredLevel;
    }

    public GameItem getItemReward() {
        return itemReward;
    }

    public void setItemReward(GameItem itemReward) {
        this.itemReward = itemReward;
    }

    public String getObjective() {
        return objective;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }
}