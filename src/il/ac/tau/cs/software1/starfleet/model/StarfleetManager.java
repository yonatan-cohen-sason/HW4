package il.ac.tau.cs.software1.starfleet.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in
	 * descending order by
	 * fire power, and then in descending order by commission year, and finally in
	 * ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
		ArrayList<Spaceship> fleet_list = new ArrayList<>(fleet);
		Collections.sort(fleet_list, StarfleetManager::comparator);
		return fleet_list.stream().map(Spaceship::toString).toList();
	}

	private static int comparator(Spaceship s1, Spaceship s2) {
		if (s1.getFirePower() != s2.getFirePower()) {
			return Integer.compare(s2.getFirePower(), s1.getFirePower());
		} else if (s2.getCommissionYear() != s1.getCommissionYear()) {
			return Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
		} else {
			return s1.getName().compareTo(s2.getName());
		}
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the
	 * number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> per_class_Map = new HashMap<String, Integer>();
		for (Spaceship ship : fleet) {
			String ship_type = ship.getClass().getSimpleName();
			if (per_class_Map.get(ship_type) == null) {
				per_class_Map.put(ship_type, 1);
			} else {
				per_class_Map.put(ship_type, 1 + per_class_Map.get(ship_type));
			}
		}
		return per_class_Map;
	}

	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of
	 * maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
		int total = 0;
		for (Spaceship ship : fleet) {
			total += ship.getAnnualMaintenanceCost();
		}
		return total;

	}

	/**
	 * Returns a set containing the names of all the fleet's weapons installed on
	 * any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> result = new HashSet<String>();
		for (Spaceship ship : fleet) {
			if (ship instanceof my_abstract_Spaceship_WithWeapons) {
				my_abstract_Spaceship_WithWeapons ship_weapons = (my_abstract_Spaceship_WithWeapons) ship;
				for (Weapon weapon : ship_weapons.getWeapon()) {
					result.add(weapon.getName());
				}
			}

		}
		return result;

	}

	/*
	 * Returns the total number of crew-members serving on board of the given
	 * fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's
	 * ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		float sumOfAges = 0;
		float numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to
	 * his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> result_map = new HashMap<Officer, Spaceship>();
		for (Spaceship ship : fleet) {
			Set<? extends CrewMember> crew_members = ship.getCrewMembers();
			Officer maxOfficer = null;
			for (CrewMember crew_member : crew_members) {
				if (crew_member instanceof Officer) {
					if (maxOfficer == null || maxOfficer.getRank().compareTo(((Officer) crew_member).getRank()) < 0) {
						maxOfficer = (Officer) crew_member;
					}
				}
			}
			if (maxOfficer != null) {
				result_map.put(maxOfficer, ship);
			}
		}
		return result_map;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of
	 * its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences,
	 * and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer
	 * has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> counting_officers = new HashMap<OfficerRank, Integer>();
		for (Spaceship ship : fleet) {
			for (CrewMember crew : ship.getCrewMembers()) {
				if (crew instanceof Officer) {
					OfficerRank rank = ((Officer) crew).getRank();
					if (counting_officers.get(rank) == null) {
						counting_officers.put(rank, 1);
					} else {
						counting_officers.put(rank, 1 + counting_officers.get(rank));
					}
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> sortedRanks = new ArrayList<>(counting_officers.entrySet());
		Collections.sort(sortedRanks, StarfleetManager::comparator);
		return sortedRanks;
	}

	private static int comparator(Map.Entry<OfficerRank, Integer> first, Map.Entry<OfficerRank, Integer> second) {
		int compare_value = first.getValue().compareTo(second.getValue());
		if (compare_value != 0) {
			return compare_value;
		}
		return first.getKey().compareTo(second.getKey());
	}

}
