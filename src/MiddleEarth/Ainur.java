package MiddleEarth;

public class Ainur extends Character {

    private String category;
    private boolean isCorrupted;

    public Ainur(String name, String title, String birthDate, String weapon, String species, String faction, String category, boolean isCorrupted) {
        super(name, title, birthDate, weapon, species, faction);
        this.category = category;
        this.isCorrupted = isCorrupted;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isCorrupted() {
        return isCorrupted;
    }

    public void setCorrupted(boolean corrupted) {
        isCorrupted = corrupted;
    }

    @Override
    public String introduction() {
        String corruption = null;
        if (isCorrupted) {corruption = " that have fallen to the shadows";}
        String firstPart = super.introduction();
        return firstPart + ". An " + getCategory() + corruption;
    }
}
