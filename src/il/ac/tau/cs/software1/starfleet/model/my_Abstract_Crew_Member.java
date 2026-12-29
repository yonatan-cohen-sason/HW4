package il.ac.tau.cs.software1.starfleet.model;
abstract public class my_Abstract_Crew_Member implements CrewMember {
    private final String name;
    private int age;
    private int yearsInService;

    public my_Abstract_Crew_Member(String name, int age, int yearsInService) {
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
    public boolean equals(Object crew_Member) {
        if (crew_Member instanceof my_Abstract_Crew_Member){
            my_Abstract_Crew_Member my_crew_Member = (my_Abstract_Crew_Member) crew_Member;
            return this.name.equals(my_crew_Member.getName());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}