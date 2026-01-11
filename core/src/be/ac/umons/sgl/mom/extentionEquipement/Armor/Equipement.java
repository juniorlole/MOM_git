package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.extentionEquipement.Modification;
import be.ac.umons.sgl.mom.item.GameItem;

public abstract class Equipement extends GameItem {
	protected int maxhit ;// pour le nombre de coups porte a la cible qui detien ce l'equipement pour le niveau
	protected int maxtime; //pour le temps de porte des equipemets comme les chaussures ou le pantalongs
	protected Modification[] modif = new Modification[2];
	//ModificationType type
	public final double alpha;
	public final double beta;
	public final double gamma;
	public Equipement(int level) {
		super("Equipement", level);
		//comment definir
		alpha = 1.5*level;
		beta = 0.3*level;
		gamma = 0.4*level;
	}
	
	public Modification getModification(int i) {
		Modification modif = null;
		try {
			modif = this.modif[i];
		}catch(IndexOutOfBoundsException e) {
			System.out.println("test ca ne marche pas");
		}
		return modif;
	}
	
}