package il.ac.tau.cs.software1.starfleet.model;

public abstract class MyCrewMember implements CrewMember {

    private final String name;
    private int age;
    private int yearsInService;

    public MyCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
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
        if (!(obj instanceof MyCrewMember) || name == null) {
            return false;
        }

        MyCrewMember that = (MyCrewMember) obj;
        if (that.name == null) {
            return false;
        }
        return name.equals(that.name);
    }
}
