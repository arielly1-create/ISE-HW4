package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class MyBattleship extends MySpaceship {

    protected List<Weapon> weapon;

    public MyBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers,
            List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapon = weapons;
    }

    @Override
    public int getFirePower() {
        return BUILTIN_FIRE_POWER + weapon.stream().mapToInt(Weapon::getFirePower).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(System.lineSeparator()).append("\tWeaponArray=").append(weapon);

        return sb.toString();
    }

    public List<Weapon> getWeapon() {
        return List.copyOf(weapon);
    }

    protected int WeaponsCost() {
        return weapon.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
    }
}
