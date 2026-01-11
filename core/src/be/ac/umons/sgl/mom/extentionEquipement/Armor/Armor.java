package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import be.ac.umons.sgl.mom.extentionEquipement.Modification;
import be.ac.umons.sgl.mom.mob.Mobile;

// un ensemble d'equipment que le personnage porte ou pas
public class Armor {
	public Mobile mob; // le personnage en question qui aura l'armure ca sera le pc ou un autre mob dans la carte
	private Equipement[] equipment = new Equipement[4];// la liste d'equipment et chaque equipment aura une place specifique
	//le casque partie 1, le boublicer place 2, le pantalong, palace 3, les chaussures place 3
	private int modif[] = new int[4];//le nombre de modificateur d'une caracteristique par case
	//0 agility    1 Strength    2 Defense    3 Life
	private double alpha[] = {1.0,1.0,1.0,1.0};
	private double beta[] = new double[4];
	private double gamma[] = new double[4];
	public Armor(Mobile mob) {
		this.mob = mob;
	}
	public void addPant(Pants p) {
		delPants();
		equipment[2] = p;
		addpoint(p);
	}
	
	public Pants delPants() { //retourne un pantalong car pour l'interface graphique on a besoin du pantalong jete pour l'afficher normalement;
		Pants p = null;
		if(equipment[2] != null) {
			p = (Pants) equipment[1];
			equipment[2] = null;
			retirePoint(p);
		}
		return p;
	}
	
	public void addShield(Shield s) {
		delShield();
		equipment[1] = s;
		addpoint(s);
	}
	public Shield delShield() { // la meme raison que delPants on retourne un shield ici
		Shield s = null;
		if(equipment[1] != null) {
			s = (Shield) equipment[2];
			equipment[1] = null;
			retirePoint(s);
		}
		return s;
	}
	public  void addShoes(Shoes s) {
		delShoes();
		equipment[3] = s;
		addpoint(s);
	}
	public Shoes delShoes() {
		Shoes s = null;
		if(equipment[3] != null) {
			s = (Shoes) equipment[3];
			equipment[3] = null;
			retirePoint(s);
		}
		return s;
	}
	public void addHat(Hat hat) {
		delHat();
		equipment[0] = hat;
		addpoint(hat);
	}
	public Hat delHat() {
		Hat hat = null;
		if(equipment[0] != null) {
			hat = (Hat) equipment[0];
			equipment[0] = null;
			retirePoint(hat);
		}
		return hat;
	}
	public boolean empty() {
		boolean bool = true;
		for(int i = 0; i < equipment.length;i++) {
			if(equipment[i] != null) {
				bool = false;
				break;
			}
		}
		return bool;
	}
	private void addpoint(Equipement e) {
		double value = 0;
		if(e.getModification(0) == e.getModification(1)) {
			/**
			 * les seules modifications
			 *  qui sont seule pour des objets
			 */
			if(e.getModification(0).equals(Modification.Defense)) {// pour l'instant y'a que deux cas que j'ai mis pour les objets
				modif[2] = modif[2] +1;
				alpha[2] = alpha[2]* e.alpha;
				beta[2] = beta[2]+e.beta;
				gamma[2] = gamma[2] + e.gamma;
				value = alpha[2]*(mob.getCharact().getDefense()+beta[2])+gamma[2];
				mob.getCharact().setDefense(value);
			}else if(e.getModification(0).equals(Modification.Agility)) {
				modif[0] = modif[0]+1;
				alpha[0] = alpha[0]* e.alpha;
				beta[0] = beta[0]+e.beta;
				gamma[0] = gamma[0] + e.gamma;
				value = alpha[0]*(mob.getCharact().getAgility()+beta[0])+gamma[0];
				mob.getCharact().setAgility(value);
			}
		}
		else {

			for(int i = 0;i < 2;i++) { //le tableau des caracteristique des modificateur est toujour egale a 2
				if(e.getModification(i).equals(Modification.Defense)) {
					modif[2] = modif[2]+1;
					alpha[2] = alpha[2]* e.alpha;
					beta[2] = beta[2]+e.beta;
					gamma[2] = gamma[2] + e.gamma;
					value = alpha[2]*(mob.getCharact().getDefense()+beta[2])+gamma[2];
					mob.getCharact().setDefense(value);
				}else if(e.getModification(i).equals(Modification.Agility)) {
					modif[0] = modif[0] + 1;
					alpha[0] = alpha[0]* e.alpha;
					beta[0] = beta[0]+e.beta;
					gamma[0] = gamma[0] + e.gamma;
					value = alpha[0]*(mob.getCharact().getAgility()+beta[0])+gamma[0];
					mob.getCharact().setAgility(value);
				}else if(e.getModification(i).equals(Modification.Life)) {
					modif[3] = modif[3] + 1;
					alpha[3] = alpha[3]* e.alpha;
					beta[3] = beta[3]+e.beta;
					gamma[3] = gamma[3] + e.gamma;
					value = alpha[3]*(mob.getCharact().getCurrentLife()+beta[3])+gamma[3];
					mob.getCharact().setCurrentLife(value);
				}else if(e.getModification(i).equals(Modification.Strength)) {
					modif[1] = modif[1]+1;
					alpha[1] = alpha[1]* e.alpha;
					beta[1] = beta[1]+e.beta;
					gamma[1] = gamma[1] + e.gamma;
					value = alpha[1]*(mob.getCharact().getStrength()+beta[1])+gamma[1];
					mob.getCharact().setStrength(value);
				}
			}
		}
	}
	@SuppressWarnings("unused")
	private void retirePoint(Equipement e) {
		double value = 0;
		if(e.getModification(0) == e.getModification(1)) {
			/**
			 * les seules modifications
			 *  qui sont seule pour des objets
			 */
			if(e.getModification(0).equals(Modification.Defense)) {// pour l'instant y'a que deux cas que j'ai mis pour les objets
				modif[2] = modif[2] - 1;
				alpha[2] = alpha[2] / e.alpha;
				beta[2] = beta[2] - e.beta;
				gamma[2] = gamma[2] - e.gamma;
				value = ( (mob.getCharact().getDefense()-e.gamma)/e.alpha ) - e.beta;
				
				mob.getCharact().setDefense(value);
			}else if(e.getModification(0).equals(Modification.Agility)) {
				modif[0] = modif[0] - 1;
				alpha[0] = alpha[0] / e.alpha;
				beta[0] = beta[0] - e.beta;
				gamma[0] = gamma[0] - e.gamma;
				value = ( (mob.getCharact().getAgility()-e.gamma)/e.alpha ) - e.beta;
				mob.getCharact().setAgility(value);
			}
		}
		else {

			for(int i = 0;i < 2;i++) { //le tableau des caracteristique des modificateur est toujour egale a 2
				if(e.getModification(i).equals(Modification.Defense)) {
					modif[2] = modif[2] - 1;
					alpha[2] = alpha[2] / e.alpha;
					beta[2] = beta[2] - e.beta;
					gamma[2] = gamma[2] - e.gamma;
					value = ( (mob.getCharact().getDefense()-e.gamma)/e.alpha ) - e.beta;
					mob.getCharact().setDefense(value);
				}else if(e.getModification(i).equals(Modification.Agility)) {
					modif[0] = modif[0] - 1;
					alpha[0] = alpha[0]/ e.alpha;
					beta[0] = beta[0] - e.beta;
					gamma[0] = gamma[0] - e.gamma;
					value = ( (mob.getCharact().getAgility()-e.gamma)/e.alpha ) - e.beta;
					mob.getCharact().setAgility(value);
				}else if(e.getModification(i).equals(Modification.Life)) {
					modif[3] = modif[3] - 1;
					alpha[3] = alpha[3]/ e.alpha;
					beta[3] = beta[3] - e.beta;
					gamma[3] = gamma[3] - e.gamma;
					value = ( (mob.getCharact().getCurrentLife()-e.gamma)/e.alpha ) - e.beta;
					mob.getCharact().setCurrentLife(value);
				}else if(e.getModification(i).equals(Modification.Strength)) {
					modif[1] = modif[1] - 1;
					alpha[1] = alpha[1] / e.alpha;
					beta[1] = beta[1] - e.beta;
					gamma[1] = gamma[1] - e.gamma;
					value = ( (mob.getCharact().getStrength()-e.gamma)/e.alpha ) - e.beta;
					mob.getCharact().setStrength(value);
				}
			}
		}
	}
	
	public double resistance() {
		double resistance = 0;
			for(int i = 0;i < equipment.length;i++) {
				if(equipment[i] != null) {
					resistance++;
				}
			}
		return Math.max(0,1 - 0.005 * resistance);
	}
}
