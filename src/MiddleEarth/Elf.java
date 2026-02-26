package MiddleEarth;

public class Elf extends Character{

    private String linage;
    private boolean foresight;
    private String kingdom;

    public Elf(String name, String title, String birthDate, String weapon, String species, String faction, String linage, String kingdom, boolean foresight) {
        super(name, title, birthDate, weapon, species, faction);
        this.linage = linage;
        this.kingdom = kingdom;
        this.foresight = foresight;
    }

    public String getLinage() {
        return linage;
    }

    public void setLinage(String linage) {
        this.linage = linage;
    }

    public boolean isForesight() {
        return foresight;
    }

    public void setForesight(boolean foresight) {
        this.foresight = foresight;
    }

    public String getKingdom() {
        return kingdom;
    }

    public void setKingdom(String kingdom) {
        this.kingdom = kingdom;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}
