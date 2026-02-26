package MiddleEarth;

public class Dwarf extends Character{

    private String house;

    public Dwarf(String name, String title, String birthDate, String weapon, String species, String faction, String house) {
        super(name, title, birthDate, weapon, species, faction);
        this.house = house;
    }

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}
