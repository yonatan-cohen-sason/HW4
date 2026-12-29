package il.ac.tau.cs.software1.starfleet.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class my_abstract_Spaceship_WithWeapons extends my_abstract_Spaceship {
    private List<Weapon> weapons;
    private int FirePower;
    private int AnnualMaintenanceCost;

    my_abstract_Spaceship_WithWeapons(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
        this.FirePower = super.getFirePower();
        this.AnnualMaintenanceCost = 0;
        CalculateAnnualMaintenanceCostFirePower();
    }

    private void CalculateAnnualMaintenanceCostFirePower() {
        for (Weapon weapon : weapons) {
			this.FirePower += weapon.getFirePower();
			this.AnnualMaintenanceCost += weapon.getAnnualMaintenanceCost();
		}
    }

    public List<Weapon> getWeapon() {
		return new ArrayList<Weapon>(this.weapons);
	}

    public int getFirePower() {
		return this.FirePower;
	}

    public int getAnnualMaintenanceCost() {
		return this.AnnualMaintenanceCost;
	}

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + this.weapons;
    }
}
