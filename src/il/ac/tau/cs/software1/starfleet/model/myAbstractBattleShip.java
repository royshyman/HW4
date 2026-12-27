package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleShip extends myAbstractSpaceShip {

    private List<Weapon> weapons;

    public myAbstractBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        super(name,commissionYear,maximalSpeed,crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon(){
        return weapons;
    }

    public int getFirePower(){
        int total = 0;
        for (Weapon w : weapons){
            total += w.getFirePower();
        }
        total += super.getFirePower();
        return total;
    }

    protected int getWeaponCost(){
        int weaponCost = 0;
		for (Weapon w : this.getWeapon()){
			weaponCost += w.getAnnualMaintenanceCost();
		}
        return weaponCost;
    }

    @Override
    public String toString(){
        return super.toString() + "\n\tWeaponArray=" + getWeapon();
    }

    
}
