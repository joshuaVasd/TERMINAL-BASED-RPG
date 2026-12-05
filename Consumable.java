public class Consumable extends Item{
    static final String HEAL = "HEAL";
    static final String RESTORE = "RESTORE";
    static final String CURE = "CURE";


    String effect;
    int effectAmount;
    int quantity;

    Consumable(String name, String description, int value, String rarity, int slotSize, boolean stackable, String effect, int effectAmount, int quantity){
        super(name,description,value,rarity,slotSize,stackable);
        this.effect = effect;
        this.effectAmount = effectAmount;
        this.quantity = quantity;
    }
}
