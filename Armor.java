public class Armor extends Item{


    public enum Armors {

        // ---- Body ----
        LEATHER_VEST("Leather Vest", 3, 1, 50, "Cinderwick shop"),
        HARDENED_VEST("Hardened Vest", 4, 3, 95, "Cinderwick shop"),
        HUNTERS_CLOAK("Hunter's Cloak", 7, 8, 210, "Mossveil shop"),
        MINERS_PLATE("Miner's Plate", 12, 12, 480, "Ironhold shop"),
        SAILCLOTH_COAT("Sailcloth Coat", 16, 17, 950, "Saltmarrow shop"),
        HOLLOWPLATE("Hollowplate", 24, 23, 0, "Hollow Keep drop"),

        // ---- Head ----
        PADDED_CAP("Padded Cap", 2, 2, 40, "Cinderwick shop"),
        WOLFHIDE_HOOD("Wolfhide Hood", 4, 7, 130, "Mossveil crafting"),
        FOREMANS_HELM("Foreman's Helm", 7, 13, 0, "Boss drop (Gorrim)"),
        ADMIRALS_CREST("Admiral's Crest", 10, 20, 0, "Boss drop (Veyra)"),

        // ---- Charms (bonus stat in comment) ----
        EMBER_CHARM("Ember Charm", 1, 4, 100, "Cinderwick shop"),            // +1 DEF, +5 HP
        WOLF_TOOTH_CHARM("Wolf-Tooth Charm", 2, 9, 180, "Mossveil crafting"), // +2 SPD
        STONEHEART_CHARM("Stoneheart Charm", 8, 14, 0, "Ironhold quest reward"), // +8 DEF
        TIDESTONE_CHARM("Tidestone Charm", 15, 19, 0, "Saltmarrow quest reward"); // +15 MP

        
        private final String itemName;
        private final int defense;
        private final int levelRequirement;
        private final int price;
        private final String shop;

        Armors(String itemName, int defense, int levelRequirement, int price, String shop){
            this.itemName = itemName;
            this.defense = defense;
            this.levelRequirement = levelRequirement;
            this.price = price;
            this.shop = shop;
        }

        public String getName(){return itemName;};
        public int getDef(){return defense;};
        public int getlvlRequirement(){return levelRequirement;};
        public int getPrice(){return price;};
        public String getShop(){return shop;};

    }


    static final String BODY = "BODY";
    static final String HEAD = "HEAD";
    static final String CHARM = "CHARM";
    
    int defenseBonus;
    String slot;
    int levelRequirement;

    Armor(String name, String description, int value, String rarity, int slotSize, boolean stackable, String character, int defenseBonus, String slot, int levelRequirement){
        super(name,description,value,rarity,slotSize,stackable, character);
        this.defenseBonus = defenseBonus;
        this.slot = slot;
        this.levelRequirement = levelRequirement;
        this.character = character;
    }
}
