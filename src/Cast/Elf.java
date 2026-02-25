package Cast;

public class Elf extends Character{

    private String linage;
    private String foresight;

    public Elf(String name, String title, String birthDate, String weapon, String species, String faction, String linage, String foresight) {
        super(name, title, birthDate, weapon, species, faction);
        this.linage = linage;
        this.foresight = foresight;
    }

    public String getLinage() {
        return linage;
    }

    public void setLinage(String linage) {
        this.linage = linage;
    }

    public String getForesight() {
        return foresight;
    }

    public void setForesight(String foresight) {
        this.foresight = foresight;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}
