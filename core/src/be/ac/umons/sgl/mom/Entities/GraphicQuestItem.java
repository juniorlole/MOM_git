package be.ac.umons.sgl.mom.Entities;

import be.ac.umons.sgl.mom.item.*;

public class GraphicQuestItem extends GraphicItem {

	private QuestItem questItem;

	public GraphicQuestItem(float x, float y, QuestItem itm) {
		super(x, y, itm);
		this.questItem = itm;
		// TODO Auto-generated constructor stub
	}

	public QuestItem getQuestItem() {
		return questItem;
	}

	public void setQuestItem(QuestItem questItem) {
		this.questItem = questItem;
	}

}
