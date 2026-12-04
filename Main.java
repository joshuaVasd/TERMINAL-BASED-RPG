import java.util.*;
public class Main{

    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        
    }

     static void titleScreen() {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║                                                ║");
        System.out.println("║              A S H F A L L                     ║");
        System.out.println("║            The Hollow Crown                    ║");
        System.out.println("║                                                ║");
        System.out.println("║     [1] New Game                               ║");
        System.out.println("║     [2] Load Game                              ║");
        System.out.println("║     [3] How to Play                            ║");
        System.out.println("║     [4] Quit                                   ║");
        System.out.println("║                                                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.print(" > ");
        System.out.println();
    }

     static void characterCreation() {
        System.out.println("══════════════ CHOOSE YOUR PATH ══════════════");
        System.out.println();
        System.out.println(" [1] WARRIOR   HP:50   ATK 12");
        System.out.println("               DEF:20  SPD:5 ");
        System.out.println("               Skill: Shield Bash (stuns)");
        System.out.println();
        System.out.println(" [2] MAGE      HP:25   ATK:20");
        System.out.println("               DEF:5  SPD:6");
        System.out.println("               Skill: Fireball (costs MP)");
        System.out.println();
        System.out.println(" [3] ROGUE     HP:40   ATK:15");
        System.out.println("               DEF:10   SPD:10");
        System.out.println("               Skill: Backstab (crit chance)");
        System.out.println();
        
        System.out.println();
    }

    static int readInt(String prompt, int num){
        while(true){
            System.out.println(prompt);
            String input = scan.nextLine();
            if(input.matches("//d{0,5}")){

            }
        }
    }
    
}