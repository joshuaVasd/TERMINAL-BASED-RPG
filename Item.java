public class Item {
    String name;
    String description;
    int value;
    String rarity;
    int slotSize;
    boolean stackable;


    Item(String name, String description, int value, String rarity, int slotSize, boolean stackable){
        this.name = name;
        this.description = description;
        this.value = value;
        this.rarity = rarity;
        this.slotSize = slotSize;
        this.stackable = stackable;
    }

    public String getName(){return name;};
    public String getDescription(){return description;};
}