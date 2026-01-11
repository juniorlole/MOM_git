package be.ac.umons.sgl.mom.extentionEquipement.Armor;

import java.util.ArrayList;

import be.ac.umons.sgl.mom.extentionEquipement.Modification;
import be.ac.umons.sgl.mom.extentionEquipement.Time;
import be.ac.umons.sgl.mom.item.GameItem;
import be.ac.umons.sgl.mom.item.OtherItem;

public class Pants extends Equipement implements Time {
	final Pocket[] poche = new Pocket[5];
	public Pants() {
		super(1);
		this.name = "pants";
		setmaxtime();
		modif[0] = Modification.Agility;
		modif[1] = Modification.Agility;
		//creation des poches
		for (int i = 0; i < poche.length;i++) {
			Pocket p = new Pocket();
			poche[i] = p;
		}
	}
	public Pants(Pocket[] p) {
		this();
		if(p.length == poche.length) {
			for(int i = 0;i < p.length;i++) {
				poche[i] = p[i];
			}
		}
	}
	public void setmaxtime() {
		this.maxtime = timemult* level; // test pour voir le temps ecoule on va voir comment marche le temps
	}
	public int getmaxtime() {
		return this.maxtime;
	}
	
	public Pocket getpocket(int i) {
		Pocket p = null;
		try {
			p = poche[i];
		}catch(IndexOutOfBoundsException e) {
			System.out.println("t'as un probleme ici");
		}
		return p;
	}
	
	public ArrayList<OtherItem> empty(int i){// au cas ou y'aurait l'option se vide les poches
		ArrayList<OtherItem> itms = new ArrayList<>();
		for(int a = 0;a < poche[i].capacity;a++) {
			itms.add(poche[i].drop(a));
		}
		return itms;
	}//retourne les objets sorti de la poche numero i
	
	
}
