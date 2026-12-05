import java.util.ArrayList;
public class Player extends Entity{


    public enum CharacterClass{
        WARRIOR(50,12,20,5,"Shield Bash"),
        MAGE(25,20,5,6,"FireBall"),
        ROGOUE(40,15,10,10,"Backstab");

            private final int hp;
            private final int atk;
            private final int def;
            private final int spd;
            private final String skill;

        CharacterClass(int hp, int atk, int def, int spd, String skill){
            this.hp = hp;
            this.atk = atk;
            this.def = def;
            this.spd = spd;
            this.skill = skill;
        }
    }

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
