package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Set;

public abstract class MySpaceship implements Spaceship {

    private static final int MAXIMAL_SPEED_MIN = 0;
    private static final int MAXIMAL_SPEED_MAX = 10;
    protected static final int BUILTIN_FIRE_POWER = 10;

    private final String name;
    private int commissionYear;
    protected float maximalSpeed;
    protected Set<CrewMember> crewMembers;

    public MySpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;

        Set<CrewMember> crewCopy = new HashSet<>(crewMembers);
        this.crewMembers = crewCopy;

        if (maximalSpeed < MAXIMAL_SPEED_MIN || maximalSpeed > MAXIMAL_SPEED_MAX) {
            this.maximalSpeed = -1;
        } else {
            this.maximalSpeed = maximalSpeed;
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return BUILTIN_FIRE_POWER;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return Set.copyOf(crewMembers);
    }

    @Override
    public int hashCode() {
        if (name == null) {
            return 0;
        }

        return name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MySpaceship) || name == null) {
            return false;
        }

        MySpaceship that = (MySpaceship) obj;
        if (that.name == null) {
            return false;
        }
        return name.equals(that.name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String sep = System.lineSeparator();

        sb.append(getClass().getSimpleName()).append(sep);
        sb.append("\tName: ").append(getName()).append(sep);
        sb.append("\tCommissionYear: ").append(getCommissionYear()).append(sep);
        sb.append("\tMaximalSpeed: ").append(getMaximalSpeed()).append(sep);
        sb.append("\tFirePower: ").append(getFirePower()).append(sep);
        sb.append("\tAnnualMaintenanceCost: ").append(getAnnualMaintenanceCost()).append(sep);
        sb.append("\tCrewMembers: ").append(getCrewMembers().size());

        return sb.toString();
    }
}
