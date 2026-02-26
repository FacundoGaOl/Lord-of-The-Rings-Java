package MiddleEarth;

public class Men extends Character {
    private String kingdom;
    private String lineage;

    public Men(String name, String title, String birthDate, String weapon, String species, String faction, String kingdom, String lineage) {
        super(name, title, birthDate, weapon, species, faction);
        this.kingdom = kingdom;
        this.lineage = lineage;
    }

    public String getKingdom() {
        return kingdom;
    }

    public void setKingdom(String kingdom) {
        this.kingdom = kingdom;
    }

    public String getLineage() {
        return lineage;
    }

    public void setLineage(String lineage) {
        this.lineage = lineage;
    }

    @Override
    public String introduction() {
        String firstPart = super.introduction();
        return firstPart+"of the "+getLineage()+" and from "+getKingdom();
    }
}

