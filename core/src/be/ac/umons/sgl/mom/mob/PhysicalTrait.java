package be.ac.umons.sgl.mom.mob;

public class PhysicalTrait {

	PhysicalType physicalType;
	
	public PhysicalTrait(PhysicalType physicalType) {
		this.physicalType = physicalType;
	}

	public PhysicalType getPhysicalType() {
		return physicalType;
	}

	public void setPhysicalType(PhysicalType physicalType) {
		this.physicalType = physicalType;
	}
}
