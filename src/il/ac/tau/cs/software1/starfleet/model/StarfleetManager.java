package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */

	private static class ShipComparator implements Comparator<Spaceship>{
		@Override
		public int compare(Spaceship s1, Spaceship s2){
			int cmp = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if(cmp!=0)
				return cmp;
			cmp = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if(cmp!=0)
				return cmp;
			return s1.getName().compareTo(s2.getName());
		}
	}

	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedFleet = new ArrayList<>(fleet);
		Collections.sort(sortedFleet, new ShipComparator());
		List<String> descriptions = new ArrayList<>();
		for (Spaceship s : sortedFleet){
			descriptions.add(s.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String,Integer> map = new HashMap<>();
		for (Spaceship s : fleet){
			String className = s.getClass().getSimpleName();
			if (map.containsKey(className))
				map.put(className,map.get(className)+1);
			else
				map.put(className,1);
		} 
		return map;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int total = 0;
		for (Spaceship s : fleet){
			total += s.getAnnualMaintenanceCost();
		}
		return total;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponTypes = new HashSet<>();
		for (Spaceship s : fleet){
			if (s instanceof myAbstractBattleShip){
				List<Weapon> weapons = ((myAbstractBattleShip)s).getWeapon();
				for (Weapon w : weapons)
					weaponTypes.add(w.getName());
			}
		}
		return weaponTypes;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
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
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		Float sumOfAges = 0f;
		int numberOfOfficers = 0;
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
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer,Spaceship> map = new HashMap<>();
		for (Spaceship s : fleet){
			List<Officer> officers = new ArrayList<>();
			for (CrewMember c : s.getCrewMembers())
				if (c instanceof Officer)
					officers.add((Officer)c);
			if (!officers.isEmpty()){
				map.put(Collections.max(officers, Comparator.comparing(Officer::getRank)), s);
			}
		}
		return map;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank,Integer> map = new HashMap<>();
		for (Spaceship s : fleet){
			for (CrewMember c : s.getCrewMembers()){
				if(c instanceof Officer){
					OfficerRank cRank = ((Officer)c).getRank();
					if (map.containsKey(cRank))
						map.put(cRank, map.get(cRank)+1);
					else
						map.put(cRank, 1);
				}
			}
		}
		List<Map.Entry<OfficerRank,Integer>> lst = new ArrayList<>(map.entrySet());
		lst.sort((e1,e2)->{
			int cmp = Integer.compare(e1.getValue(), e2.getValue());
			if (cmp != 0)
				return cmp;
			return e1.getKey().compareTo(e2.getKey());
		});
		return lst;
	}

}
