import java.util.*;
public class Main{

    static Scanner scan = new Scanner(System.in);
    public static void main(String[] args) {

    }

     static void MainMenu() {
        System.out.println("                                               ");
        System.out.println("             A S H F A L L                     ");
        System.out.println("            The Hollow Crown                   ");
        System.out.println("                                               ");
        System.out.println("     [1] New Game                              ");
        System.out.println("     [2] Load Game                             ");
        System.out.println("     [3] How to Play                           ");
        System.out.println("     [4] Quit                                  ");
        System.out.println("                                               ");
        System.out.print(" > ");
        int menuChoice = readInt("Enter Option: ", 1, 4);
        switch (menuChoice) {
            case 1 -> {characterCreation();}
            case 2 -> {System.out.println("under construction");}
            case 3 -> {System.out.println("under construction");}
            case 4 -> {System.out.println("under construction");}
            default ->{System.out.println("Invalid choice");}
        }
    }

     static void characterCreation() {
        System.out.println("=============== CHOOSE YOUR PATH ===============");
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
        int characterChoice = readInt("Enter choice: ", 1, 3);
        switch (characterChoice) {
           case 1 ->{

           }
        }
        
    }


    static void Shop(Player player){
        while(true){
            System.out.println("========== BLACKSMITH: BRAN ==========");
            System.out.println("Fire's hot, prices are fair. What'll it be?");
            System.out.println();
            System.out.printf("Your gold: %d%n",player.gold);
            System.out.println("======================================");
            String[] options = {"Buy", "Sell", "Leave"}; 
            for(int i = 0; i < options.length; i++){
                System.out.println("[ " + i + " ] " + options[i]);
            }
            int shopChoice = readInt("Enter choice: ", 1, 3 );
        }
    }

    



    //HELPER METHODS
     static int readInt(String prompt, int min, int max){
        while(true){
            System.out.print(prompt);
            String input = scan.nextLine().trim();
            if(input.matches("\\d{0,5}")){
                int n = Integer.parseInt(input);    
                if(n >= min && n <= max) return n;
            }
            System.out.printf("Enter a number between: %d and %d%n",min,max);
        }
    }
    


}