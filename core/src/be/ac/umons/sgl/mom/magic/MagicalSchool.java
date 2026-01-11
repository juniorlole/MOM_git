package be.ac.umons.sgl.mom.magic;

public class MagicalSchool {
	
	private MagicalType magicalType;
	
	public MagicalSchool(MagicalType magicalType) {
		this.setMagicalType(magicalType);
	}

	public MagicalType getMagicalType() {
		return magicalType;
	}

	public void setMagicalType(MagicalType magicalType) {
		this.magicalType = magicalType;
	}
}
