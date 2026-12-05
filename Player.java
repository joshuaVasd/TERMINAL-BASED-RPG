import java.util.ArrayList;
public class Player extends Entity{


   

    static final String WARRIOR = "WARRIOR";
    static final String MAGE = "MAGE";
    static final String ROGUE = "ROGUE";


    int xp;
    int xpToNext;
    int gold;
    ArrayList<Item> items = new ArrayList<>();
    String playerClass;

    Player(int hp, int currentHp, int maxHp, String name, int atk, int defense, int speed, int mp, String skill,int xpToNext, ArrayList<Item> items, int xp, int xoToNext, int gold,String playerClass){
        super(hp,currentHp,maxHp,name,atk,defense,speed,mp,skill);
        this.xp = xp;
        this.xpToNext = xpToNext;
        this.gold = gold;
        this.items = items;
        this.playerClass = playerClass;
    }
}
