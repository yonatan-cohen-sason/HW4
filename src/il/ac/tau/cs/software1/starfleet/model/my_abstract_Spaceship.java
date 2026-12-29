package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class my_abstract_Spaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private int FirePower;
    private static final int basic_firepower = 10;
    

    public my_abstract_Spaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.FirePower = basic_firepower;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getCommissionYear() {
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return this.maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return this.crewMembers;
    }

    public int getFirePower() {
		return this.FirePower;
	}

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Spaceship) {
            Spaceship other = (Spaceship) obj;
            return this.name.equals(other.getName());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public String toString() {
        String str = getClass().getSimpleName() + "\n\tName=" + this.name + "\n\tCommissionYear=" + this.commissionYear + "\n\tMaximalSpeed=" + this.maximalSpeed +"\n\tFirePower=" + this.getFirePower() + "\n\tCrewMembers=" + this.crewMembers.size() + "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
        return str;
    }
}
