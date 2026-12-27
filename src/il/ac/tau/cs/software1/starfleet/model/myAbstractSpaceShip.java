package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceShip implements Spaceship {

    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    private static final int BASE_FIRE_POWER = 10;

    public myAbstractSpaceShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName(){
        return name;
    }
    @Override
    public int getCommissionYear(){
        return commissionYear;
    }
    @Override
    public float getMaximalSpeed(){
        return maximalSpeed;
    }
    @Override
    public Set<? extends CrewMember> getCrewMembers() {
		return crewMembers;
	}
    @Override
    public int getFirePower() {
		return BASE_FIRE_POWER;
	}

    public boolean equals(Object obj){
        if (this == obj)
            return true;
        if (!(obj instanceof Spaceship))
            return false;
        Spaceship other = (Spaceship) obj;
        return Objects.equals(this.name, other.getName());
    }

    public int hashCode(){
        return Objects.hash(name);
    }

    @Override
    public String toString(){
        return getClass().getSimpleName()
                + "\n\tName=" + getName()
                + "\n\tCommissionYear=" + getCommissionYear()
                + "\n\tMaximalSpeed=" + getMaximalSpeed()
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + getCrewMembers().size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
    
    
}
