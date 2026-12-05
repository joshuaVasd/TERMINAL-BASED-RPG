public class Weapon extends Item{
    int attackBonus;
    int levelRequirement;
    String[] allowedClasses;
    int critBonus;
    
    Weapon(String name, String description, int value, String rarity, int slotSize, boolean stackable, int attackBonus, int levelRequirement, String[] allowedClasses, int critBonus){
        super(name,description,value,rarity,slotSize,stackable);
        this.attackBonus = attackBonus;
        this.levelRequirement = levelRequirement;
        this.allowedClasses = allowedClasses;
        this.critBonus = critBonus;
    }
}
