package il.ac.tau.cs.software1.starfleet.model;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StarfleetManager {

    /**
     * Returns a list containing string representation of all fleet ships,
     * sorted in descending order by fire power, and then in descending order by
     * commission year, and finally in ascending order by name
     */
    public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
        if (fleet == null) {
            return List.of();
        }

        Comparator<Spaceship> comparator = Comparator
                .comparingInt(Spaceship::getFirePower).reversed()
                .thenComparing(Comparator.comparingInt(Spaceship::getCommissionYear).reversed())
                .thenComparing(Spaceship::getName);

        return fleet.stream()
                .sorted(comparator)
                .map(Spaceship::toString)
                .collect(Collectors.toList());
    }

    /**
     * Returns a map containing ship type names as keys (the class name) and the
     * number of instances created for each type as values
     */
    public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
        if (fleet == null) {
            return Collections.emptyMap();
        }

        Map<String, Integer> counts = new HashMap<>();
        for (Spaceship ship : fleet) {
            String className = ship.getClass().getSimpleName();
            counts.merge(className, 1, Integer::sum);
        }
        return counts;
    }

    /**
     * Returns the total annual maintenance cost of the fleet (which is the sum
     * of maintenance costs of all the fleet's ships)
     */
    public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
        if (fleet == null) {
            return 0;
        }

        return fleet.stream().mapToInt(Spaceship::getAnnualMaintenanceCost).sum();
    }

    /**
     * Returns a set containing the names of all the fleet's weapons installed
     * on any ship
     */
    public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
        if (fleet == null) {
            return Collections.emptySet();
        }

        Set<String> weaponNames = new HashSet<>();
        for (Spaceship ship : fleet) {
            if (ship instanceof MyBattleship battleship) {
                List<Weapon> weapons = battleship.getWeapon();
                for (Weapon weapon : weapons) {
                    if (weapon != null) {
                        weaponNames.add(weapon.getName());
                    }
                }
            }
        }
        return weaponNames;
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
        int sumOfAges = 0;
        int numberOfOfficers = 0;
        for (Spaceship ship : fleet) {
            for (CrewMember crewMember : ship.getCrewMembers()) {
                if (crewMember instanceof Officer) {
                    sumOfAges += crewMember.getAge();
                    numberOfOfficers++;
                }
            }
        }
        return sumOfAges / (float) numberOfOfficers;
    }

    /*
     * Returns a map mapping the highest ranking officer on each ship (as keys), to
     * his ship (as values).
     * Ships that have no officers are ignored.
     */
    public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
        if (fleet == null) {
            return Collections.emptyMap();
        }

        Map<Officer, Spaceship> result = new HashMap<>();
        for (Spaceship ship : fleet) {
            if (ship == null || ship.getCrewMembers() == null) {
                continue;
            }

            Officer highestOfficer = null;
            for (CrewMember member : ship.getCrewMembers()) {
                if (member instanceof Officer officer) {
                    if (highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank()) > 0) {
                        highestOfficer = officer;
                    }
                }
            }

            if (highestOfficer != null) {
                result.put(highestOfficer, ship);
            }
        }
        return result;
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
        if (fleet == null) {
            return Collections.emptyList();
        }

        Map<OfficerRank, Integer> rankCounts = new EnumMap<>(OfficerRank.class);
        for (Spaceship ship : fleet) {
            if (ship == null || ship.getCrewMembers() == null) {
                continue;
            }
            for (CrewMember member : ship.getCrewMembers()) {
                if (member instanceof Officer officer) {
                    OfficerRank rank = officer.getRank();
                    if (rank != null) {
                        rankCounts.merge(rank, 1, Integer::sum);
                    }
                }
            }
        }

        Comparator<Map.Entry<OfficerRank, Integer>> comparator = Comparator
                .comparingInt(Map.Entry<OfficerRank, Integer>::getValue)
                .thenComparing(Map.Entry::getKey);

        return rankCounts.entrySet().stream().sorted(comparator).collect(Collectors.toList());
    }

}
