package Cast;

public class Man extends Character {
    private String kingdom;
    private String race;
    private String lineage;

    public Man(String name, String title, String birthDate, String weapon, String species, String faction, String kingdom, String race, String lineage) {
        super(name, title, birthDate, weapon, species, faction);
        this.kingdom = kingdom;
        this.race = race;
        this.lineage = lineage;
    }

    public String getKingdom() {
        return kingdom;
    }

    public void setKingdom(String kingdom) {
        this.kingdom = kingdom;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String getLineage() {
        return lineage;
    }

    public void setLineage(String lineage) {
        this.lineage = lineage;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}

