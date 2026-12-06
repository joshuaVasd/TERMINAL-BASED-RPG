public class Item {

    static final String LEGENDARY = "LEGENDARY";
    static final String COMMON = "COMMON";
    static final String RARE = "RARE";
    static final String QUEST_ITEM = "QUEST ITEM";




    String name;
    String description;
    int value;
    String rarity;
    int slotSize;
    boolean stackable;
    String character;

    Item(String name, String description, int value, String rarity, int slotSize, boolean stackable, String character){
        this.name = name;
        this.description = description;
        this.value = value;
        this.rarity = rarity;
        this.slotSize = slotSize;
        this.stackable = stackable;
        this.character = character;
    }

    public String getName(){return name;};
    public String getDescription(){return description;};
}