public class Armor extends Item{
    static final String BODY = "BODY";
    static final String HEAD = "HEAD";
    static final String CHARM = "CHARM";
    
    int defenseBonus;
    String slot;
    int levelRequirement;

    Armor(String name, String description, int value, String rarity, int slotSize, boolean stackable, int defenseBonus, String slot, int levelRequirement){
        super(name,description,value,rarity,slotSize,stackable);
        this.defenseBonus = defenseBonus;
        this.slot = slot;
        this.levelRequirement = levelRequirement;
    }
}
