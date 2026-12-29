package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends my_abstract_Spaceship {
	private int cargoCapacity;
	private int passengerCapacity;
	private static final int basic_cost = 3000;
	private static final int cost_per_ton = 5;
	private static final int cost_per_passenger = 3;
	private int AnnualMaintenanceCost;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
		this.AnnualMaintenanceCost = basic_cost + cost_per_ton * cargoCapacity + cost_per_passenger * passengerCapacity;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return this.AnnualMaintenanceCost;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.passengerCapacity;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tCargoCapacity=" + this.cargoCapacity + "\n\tPassengerCapacity=" + this.passengerCapacity;
	}
}
