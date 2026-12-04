public class Entity {
    int hp;
    int currentHp;
    int maxHp;
    String name;
    int atk;
    int defense;
    int speed;
    int mp;
    String skill;

    Entity(int hp, int currentHp, int maxHp, String name, int atk, int defense, int speed, int mp, String skill){
        this.hp = hp;
        this.currentHp = currentHp;
        this.maxHp = maxHp;
        this.name = name;
        this.atk = atk;
        this.defense = defense;
        this.speed = speed;
        this.mp = mp;
        this.skill = skill;
    }

    public void displayInfo(){
        System.out.println("======================");
        System.out.printf("Name: %d%n",name);
        System.out.printf("HP: %d%n",hp);
        System.out.printf("defense: %d%n",defense);
        System.out.printf("Attack: %d%n",atk);
        System.out.printf("Speed: %d%n",speed);
        System.out.printf("MP: %d%n",mp);
        System.out.printf("Skill: %s%n",skill);   
        System.out.println("======================");
    }
}
