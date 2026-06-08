import java.util.Scanner;

public class Game {
    private Hero newHero;
    public Game(Hero player){
        this.newHero = player;
    }
    public void run (Hero player){
        if(player.getProgress() < 1) {
            System.out.println("The game has started....");
            player.setProgress(1);
            nameCharacter(player);
            GameMenu();
        } else if (player.getProgress() >= 1 & player.getProgress() < 5) {
            System.out.println("Welcome back to the game");
            GameMenu();
        } else{
            System.out.println("Victory ! You completed the game Magic Adventure ");
            System.out.println("            Congratulations :D ");
            System.out.println("This game is over but you can start a new one in main menu ");
        }
    }
    public void nameCharacter(Hero hero){
        System.out.println("pick a name for your hero:");
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        hero.setName(name);
    System.out.println(getCharacterInfo(newHero));
    }

    public void GameMenu(){
        System.out.println("What would you like to do next?");
        System.out.println("1. Explore the world");
        System.out.println("2. Fight a monster");
        System.out.println("3. Rest");
        System.out.println("4. See hero's stats");
        Scanner input = new Scanner(System.in);
        int choice = input.nextInt();
        switch(choice){
            case 1:
                System.out.println("You explore the world and find a hidden treasure!");
                break;
            case 2:
                System.out.println("You fight a monster and win!");
                break;
            case 3:
                System.out.println("You rest and recover your health.");
                break;
            case 4:
                System.out.println("This is how your hero is doing: ");
                System.out.println(getCharacterInfo(getHero()));
                break;
            default:
                System.out.println("Invalid choice. Please choose a number between 1 and 3.");
        }
    }
    public String getCharacterInfo(Hero hero){
        return "Name: " + hero.getName() + "\nHealth: " + hero.getHealth() + "\nExperience: " + hero.getExp();
    }
    public Hero getHero(){return newHero;}

}
