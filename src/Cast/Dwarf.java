package Cast;

public class Dwarf extends Character{

    private String house;
    private String beardLength;

    public Dwarf(String name, String title, String birthDate, String weapon, String species, String faction, String house, String beardLength) {
        super(name, title, birthDate, weapon, species, faction);
        this.house = house;
        this.beardLength = beardLength;
    }

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    public String getBeardLength() {
        return beardLength;
    }

    public void setBeardLength(String beardLength) {
        this.beardLength = beardLength;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}
