public class Consumable extends Item{




    public enum Consumables {

    // ---- Healing (HP) ----
    MINOR_POTION("Minor Potion", 30, 1, 15, "All shops", "HEAL"),
    POTION("Potion", 80, 6, 45, "Mossveil onward", "HEAL"),
    GREATER_POTION("Greater Potion", 200, 11, 120, "Ironhold onward", "HEAL"),
    HOLLOW_ELIXIR("Hollow Elixir", 500, 16, 300, "Saltmarrow onward", "HEAL"),

    // ---- Mana (MP) ----
    MINOR_MANA_DRAUGHT("Minor Mana Draught", 15, 1, 20, "All shops", "RESTORE"),
    MANA_DRAUGHT("Mana Draught", 40, 6, 55, "Mossveil onward", "RESTORE"),
    GREATER_MANA_DRAUGHT("Greater Mana Draught", 100, 11, 140, "Ironhold onward", "RESTORE"),

    // ---- Battle buffs (last one battle) ----
    WHETSTONE("Whetstone", 5, 6, 50, "Mossveil onward", "BUFF"),   // +5 ATK
    IRON_TONIC("Iron Tonic", 5, 11, 50, "Ironhold onward","BUFF"), // +5 DEF

    // ---- Utility ----
    ANTIDOTE("Antidote", 0, 1, 25, "All shops", "UTILITY"),            // cures poison
    SMOKE_BOMB("Smoke Bomb", 0, 1, 60, "Cinderwick onward", "UTILITY"), // guaranteed flee (not bosses)

    // ---- Special ----
    PHOENIX_ASH("Phoenix Ash", 50, 16, 400, "Saltmarrow onward", "SPECIAL"),  // revive at 50% HP
    ASHKEEPERS_FLASK("Ashkeeper's Flask", 100, 1, 0, "Maren (one per area)",  "SPECIAL"); // restore 100% HP and MP

    private final String itemName;
    private final int effect;
    private final int levelRequirement;
    private final int price;
    private final String source;
    private final String effectType;
    

    Consumables(String itemName, int effect, int levelRequirement, int price, String source, String effectType){
        this.itemName = itemName;
        this.effect = effect;
        this.levelRequirement = levelRequirement;
        this.price = price;
        this.source = source;
        this.effectType = effectType;
    }

    public String getItemName(){return itemName;};
    public int getEffect(){return effect;};
    public int getLvlRequirement(){return levelRequirement;};
    public int getPrice(){return price;};
    public String getSource(){return source;};
    public String getEffectType(){return effectType;};

}



    static final String HEAL = "HEAL";
    static final String RESTORE = "RESTORE";
    static final String BUFF = "BUFF";
    static final String UTILITY = "UTILITY";
    static final String SPECIAL = "SPECIAL";
    static final String CURE = "CURE";


    String effect;
    int effectAmount;
    int quantity;

    Consumable(String name, String description, int value, String rarity, int slotSize, boolean stackable, String character ,String effect, int effectAmount, int quantity){
        super(name,description,value,rarity,slotSize,stackable, character);
        this.effect = effect;
        this.effectAmount = effectAmount;
        this.quantity = quantity;
        this.character = character;
    }
}
