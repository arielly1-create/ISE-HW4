package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {

    private static final int COST_PER_CLOACKING_DEVICE = 50;

    private static int cloackingDevices = 0;

    public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
        cloackingDevices += 1;
    }

    // Creates a stealth cruiser with the standard weapons (see the assignment document)
    public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100));
        this(name, commissionYear, maximalSpeed, crewMembers, weapons);
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return super.getAnnualMaintenanceCost() + COST_PER_CLOACKING_DEVICE * cloackingDevices;
    }

}
