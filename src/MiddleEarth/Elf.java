package MiddleEarth;

public class Elf extends Character{

    private String lineage;
    private boolean foresight;
    private String kingdom;

    public Elf(String name, String title, String birthDate, String weapon, String species, String faction, String linage, String kingdom, boolean foresight) {
        super(name, title, birthDate, weapon, species, faction);
        this.lineage = linage;
        this.kingdom = kingdom;
        this.foresight = foresight;
    }

    public String getLineage() {
        return lineage;
    }

    public void setLineage(String linage) {
        this.lineage = linage;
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
        String watch = null;
        if(foresight) { watch = " I can see the future";}
        String firstPart = super.introduction();
        return firstPart+" of the "+getLineage()+" from "+getKingdom()+ watch;
    }
}
