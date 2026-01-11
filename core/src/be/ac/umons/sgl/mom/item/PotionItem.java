package be.ac.umons.sgl.mom.item;

public class PotionItem extends GameItem {
    /**
     * the constructor of the GameItem object
     *
     * @param name  the name we want to assign to the item
     * @param level
     */

    private int healingValue;

    public PotionItem(String name, int level) {
        super(name, level);
        this.healingValue = level * 100;
    }

    public void setHealingValue(int healingValue) {
        this.healingValue = healingValue;
    }

    public int getHealingValue() {
        return healingValue;
    }
}
