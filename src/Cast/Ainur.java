package Cast;

public class Ainur extends Character {

    private String category;
    private String physicalForm;
    private boolean isCorrupted;

    public Ainur(String name, String title, String birthDate, String weapon, String species, String faction, String category, String physicalForm, boolean isCorrupted) {
        super(name, title, birthDate, weapon, species, faction);
        this.category = category;
        this.physicalForm = physicalForm;
        this.isCorrupted = isCorrupted;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhysicalForm() {
        return physicalForm;
    }

    public void setPhysicalForm(String physicalForm) {
        this.physicalForm = physicalForm;
    }

    public boolean isCorrupted() {
        return isCorrupted;
    }

    public void setCorrupted(boolean corrupted) {
        isCorrupted = corrupted;
    }

    @Override
    public String introduction() {
        return "I'm "+getName();
    }
}
