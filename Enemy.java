import java.util.ArrayList;
public class Enemy extends Entity{
    int xpReward;
    int goldReward;
    ArrayList<Item> lootTable;
    int area;
    boolean isBoss;
    ArrayList<String> dialogue;
    int phase;

    Enemy(int hp, int currentHp, int maxHp, String name, int atk, int defense, int speed, int mp, String skill,int xpReward, int goldReward, ArrayList<Item> lootTable, int area, boolean isBoss, ArrayList<String> dialogue, int phase){
        super(hp,currentHp,maxHp,name,atk,defense,speed,mp,skill);
        this.xpReward = xpReward;
        this.goldReward = goldReward;
        this.lootTable = lootTable;
        this.area = area;
        this.isBoss = isBoss;
        this.dialogue = dialogue;
        this.phase = phase;
    }
}
