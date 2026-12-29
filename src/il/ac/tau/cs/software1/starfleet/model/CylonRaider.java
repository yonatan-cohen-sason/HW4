package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends my_abstract_Spaceship_WithWeapons {
	private int AnnualMaintenanceCost;
	private static final int cost_engines = 1200;
	private static final int basic_cost = 3500;
	private static final int cost_crewMembers = 500;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.AnnualMaintenanceCost = basic_cost + super.getAnnualMaintenanceCost() + (int) (cost_engines * maximalSpeed) + (int) (cost_crewMembers * crewMembers.size());
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return this.AnnualMaintenanceCost;
	}
}
