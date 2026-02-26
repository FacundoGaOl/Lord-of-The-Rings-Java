package MiddleEarth;

public abstract class Character {
    private String name;
    private String title;
    private String birthDate;
    private String weapon;
    private String species;
    private String faction;


    public Character(String name, String title, String birthDate, String weapon, String species, String faction) {
        this.name = name;
        this.title = title;
        this.birthDate = birthDate;
        this.weapon = weapon;
        this.species = species;
        this.faction = faction;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getFaction() {
        return faction;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public String introduction(){
        return "I'm "+getName()+", the " +getTitle()+ " My "+ getWeapon()+ " defends the " + getFaction()+". I'm a "+getSpecies();
    };
}
