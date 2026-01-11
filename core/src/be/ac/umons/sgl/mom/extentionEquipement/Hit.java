package be.ac.umons.sgl.mom.extentionEquipement;

public interface Hit {// l'interface pour les coup a recevoir pour que le bouclier soit detruit
	int hitmult = 5;
	int getmaxhit();
	void reducehit();
	void setmaxhit();
}
