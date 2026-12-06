public class Weapon extends Item{

    public enum Weapons{
        // ---- Warrior ----
        RUSTY_BLADE("Rusty Blade", 2, 1, 30, "Cinderwick shop","WARRIOR"),
        IRON_SWORD("Iron Sword", 4, 3, 80, "Cinderwick shop","WARRIOR"),
        TAMS_HAMMER("Tam's Hammer", 6, 5, 0, "Boss drop", "WARRIOR"),
        STEEL_SWORD("Steel Sword", 9, 8, 240, "Mossveil shop", "WARRIOR"),
        MINERS_PICKBLADE("Miner's Pickblade", 14, 12, 520, "Ironhold shop", "WARRIOR"),
        BRINEBREAKER("Brinebreaker", 20, 18, 1100, "Saltmarrow shop", "WARRIOR"),
        CROWN_CLEAVER("Crown-Cleaver", 30, 24, 0, "Boss drop", "WARRIOR"),

        // ---- Mage ----
        CRACKED_STAFF("Cracked Staff", 2, 1, 30, "Cinderwick shop", "MAGE"),
        EMBER_ROD("Ember Rod", 5, 4, 95, "Cinderwick shop", "MAGE"),
        OAKHEART_STAFF("Oakheart Staff", 9, 8, 240, "Mossveil shop", "MAGE"),
        CRYSTAL_FOCUS("Crystal Focus", 14, 12, 520, "Ironhold shop", "MAGE"),
        TIDECALLER_STAFF("Tidecaller Staff", 20, 18, 1100, "Saltmarrow shop", "MAGE"),
        STAFF_OF_ASHES("Staff of Ashes", 30, 24, 0, "Boss drop", "MAGE"),

        // ---- Rogue ----
        CHIPPED_DAGGER("Chipped Dagger", 2, 1, 30, "Cinderwick shop", "ROGUE"),
        TWIN_KNIVES("Twin Knives", 4, 3, 80, "Cinderwick shop", "ROGUE"),
        SYLRAS_FANG("Sylra's Fang", 8, 10, 0, "Boss drop", "ROGUE"),
        VENOMEDGE("Venomedge", 13, 12, 520, "Ironhold shop", "ROGUE"),
        GUTTER_STILETTO("Gutter Stiletto", 20, 18, 1100, "Saltmarrow shop", "ROGUE"),
        WHISPER_OF_THE_HOLLOW("Whisper of the Hollow", 30, 24, 0, "Boss drop", "ROGUE");


        
        private final String itemName;
        private final int atk;
        private final int levelRequirement;
        private final int price;
        private final String drop;
        private final String character;

        Weapons(String itemName,int atk, int levelRequirement, int price, String drop, String character){
            this.itemName = itemName;
            this.atk = atk;
            this.levelRequirement = levelRequirement;
            this.price = price;
            this.drop = drop;
            this.character = character;
        }

        public String getItemName(){return itemName;};
        public int getAtk(){return atk;};
        public int getLvlRequirement(){return levelRequirement;};
        public int getPrice(){return price;};
        public String getDrop(){return drop;};
        public String character(){return character;};

    }


    int attackBonus;
    int levelRequirement;
    String[] allowedClasses;
    int critBonus;
    
    Weapon(String name, String description, int value, String rarity, int slotSize, boolean stackable,String character, int attackBonus, int levelRequirement, String[] allowedClasses, int critBonus){
        super(name,description,value,rarity,slotSize,stackable, character);
        this.attackBonus = attackBonus;
        this.levelRequirement = levelRequirement;
        this.allowedClasses = allowedClasses;
        this.critBonus = critBonus;
    }
}
