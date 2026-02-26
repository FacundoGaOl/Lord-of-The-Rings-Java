import MiddleEarth.Character;
import MiddleEarth.Men;
import MiddleEarth.Elf;
import MiddleEarth.Ainur;
import MiddleEarth.Dwarf;
import MiddleEarth.Creature;

public class Main{
    static void main() {
        Character aragorn = new Men ("Aragorn","Elessar Telcontar","Third Age","Andúril", "Men", "Company of the Ring","Eriador","dúnedain");
        Character frodo = new Men ("Frodo","Nine-fingered Frodo","Third Age","Sting","Halflings","Company of the Ring","The Shire","fellohides");
        Character eowyn = new Men ("Éowyn","White Lady of Rohan","Third Age","Sting","Men","Free People of Middle-Earth","Rohan","rohirrim(Edain)");
        Character galadriel = new Elf ("Galadriel", "Lady of Light", "Years of the Trees", "Nenya", "Elf","Free People of Middle-Earth","Ñoldor", "Lothlórien", true);
        Character legolas = new Elf ("Legolas", "Prince of Mirkwood", "Third Age", "Galadhrim Bow","Elf","Company of the Ring","Sindar", "Mirkwood", false);
        Character elrond = new Elf ("Elrond", "Lord of Imladris", "First Age", "Vilya","Elf", "Free People of Middle-Earth","Half-elven", "Rivendell", false);
        Character gimli = new Dwarf ("Gimli", "Lockbearer", "Third Age", "Double-bitted Axe", "Dwarf","Company of the Ring", "Longbeards");
        Character thorin = new Dwarf ("Thorin", "Oakenshield", "Third Age", "Orcrist", "Dwarf","Thorin's Company", "Line of Durin");
        Character balin = new Dwarf ("Balin", "Lord of Moria", "Third Age", "Royal Mace","Dwarf", "Thorin's Company", "Longbeards");
        Character gandalf =new Ainur("Gandalf", "The Grey", "Before Time", "Glamdring", "Maiar","Company of the Ring","Istari",false);
        Character saruman =new Ainur("Saruman", "The White", "Before Time", "Wizard Staff", "Maiar", "Isengard","Istari",true);
        Character sauron =new Ainur("Sauron", "The Dark Lord", "Before Time", "The One Ring", "Maiar", "Mordor","Ainur",true);
        Character azog = new Creature ("Azog", "The Defiler", "Third Age", "Great Mace","Pale orcs", "Moria Orcs", "Moria");
        Character witchKing = new Creature ("Witch-king of Angmar", "Lord of the Nazgûl", "Second Age", "Morgul-blade","Wraiths", "The Nine", "Dol Guldur");
        Character treebeard = new Creature ("Treebeard","Shepherd of the Forest","During Years of the Trees","His limbs","Ent","Free People of Middle-Earth","Fangorn");

        Character[] MiddleEarthCharacters = {aragorn, frodo, eowyn, galadriel, legolas, elrond, gimli, thorin, balin, gandalf, saruman, sauron, azog, witchKing, treebeard};

        for (Character person : MiddleEarthCharacters) {
            System.out.println(person.introduction());
        }
    }
}