package Cast;

public class Man extends Character {
    private String kingdom;
    private String race;

    public Man(String name, String title, String birthDate, String weapon, String kingdom, String species) {
        super(name, title, birthDate, weapon, species);
        this.kingdom = kingdom;
        this.race = race;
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

}

