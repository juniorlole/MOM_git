package be.ac.umons.sgl.mom.Quest;

import be.ac.umons.sgl.mom.Entities.GraphicItem;
import be.ac.umons.sgl.mom.Entities.GraphicQuestItem;
import be.ac.umons.sgl.mom.item.PotionItem;
import be.ac.umons.sgl.mom.item.QuestItem;
import be.ac.umons.sgl.mom.mob.Friendly;
import be.ac.umons.sgl.mom.mob.Player;

public class SecondQuest extends Quest {

    private GraphicQuestItem graphicLaptop;

    private QuestItem laptop;

    public SecondQuest(Friendly pnj, Player player) {
        super(pnj, player);
        this.setRequiredLevel(10);
        this.setXPreward(100); // might change
        this.setItemReward(new PotionItem("Healing potion",12)); // might change
        this.setObjective("Find the laptop of the professor");
        this.setGraphicLaptop(new GraphicQuestItem(90,90,new QuestItem("Laptop",10))); // must change location
        this.setLaptop(this.graphicLaptop.getQuestItem());
    }

    public QuestItem getLaptop() {
        return laptop;
    }

    public void setLaptop(QuestItem laptop) {
        this.laptop = laptop;
    }

    public GraphicItem getGraphicLaptop() {
        return graphicLaptop;
    }

    public void setGraphicLaptop(GraphicQuestItem graphicLaptop) {
        this.graphicLaptop = graphicLaptop;
    }
}
