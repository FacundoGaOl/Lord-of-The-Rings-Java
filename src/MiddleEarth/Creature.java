package MiddleEarth;

public class Creature extends Character{

    private String habitat;

    public Creature(String name, String title, String birthDate, String weapon, String species, String faction, String habitat) {
        super(name, title, birthDate, weapon, species, faction);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    @Override
    public String introduction() {
        String firstPart = super.introduction();
        return firstPart + " from " + getHabitat();
    }
}
