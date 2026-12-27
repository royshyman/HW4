package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember{
    private int age;
    private String name;
    private int yearsInService;
    
    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    public int getAge(){
        return age;
    }
    public int getYearsInService(){
        return yearsInService;
    }
    public String getName(){
        return name;
    }

    public boolean equals(Object obj){
        if (this == obj)
            return true;
        if (!(obj instanceof CrewMember))
            return false;
        CrewMember other = (CrewMember) obj;
        return Objects.equals(this.name, other.getName());
    }

    public int hashCode(){
        return Objects.hash(name);
    }
}