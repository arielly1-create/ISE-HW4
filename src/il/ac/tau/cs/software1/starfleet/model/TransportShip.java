package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends MySpaceship {

    private static final int BASE_TRANSPORTSHIP_COST = 3000;
    private static final int COST_PER_MEGATON_CARGO = 5;
    private static final int COST_PER_PASSENEGER = 3;

    private int cargoCapacity; // In megaton
    private int passengerCapacity;

    public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers,
            int cargoCapacity, int passengerCapacity) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.cargoCapacity = cargoCapacity;
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return BASE_TRANSPORTSHIP_COST + COST_PER_MEGATON_CARGO * cargoCapacity
                + COST_PER_PASSENEGER * passengerCapacity;
    }

    // How many passengers the ship can carry
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        String sep = System.lineSeparator();

        sb.append(sep).append("\tCargoCapacity=").append(cargoCapacity);
        sb.append(sep).append("\tPassengerCapacity=").append(passengerCapacity);

        return sb.toString();
    }
}
