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
}
