import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

import static java.util.Objects.nonNull;

public class GameApp {
    private Game game;

    public static void main(String[] args) {

        GameApp app = new GameApp();
        while (true) {
            app.menuChoice();
            app.menuSelect(new Scanner(System.in).nextInt());

        }
    }

    public void print(String message) {
        System.out.println(message);
    }

    public void menuChoice() {
        print(" 1. Start new Game");
        print(" 2. Resume game");
        print(" 3. Load game");
        print(" 4. Save game");
        print(" 5. Quit");
    }

    public void menuSelect(int number) {
        switch (number) {
            case 1:
                print("New game started! Good luck!");
                Hero player = new Hero("Hero", 100, 0, 0);
                game = new Game(player);
                game.run(player);
                break;
            case 3:
                loadGame();

                break;
            case 4:
                print("Saving game...");
                saveGame();
                break;
            case 5:
                print("Thank you for playing! Goodbye!");
                System.exit(0);
                break;
            default:
                print("Invalid choice. Please choose a number between 1 and 10.");
        }
    }

    private Boolean hasRunningGame() {
        return nonNull(game);
    }


    public void saveGame() {
        if (!hasRunningGame()) {
            print("No game to save! Please start a new game first.");
        } else {
            try (PrintWriter writer = new PrintWriter("save.txt")) {
                writer.println(game.getHero().getName());
                writer.println(game.getHero().getHealth());
                writer.println(game.getHero().getExp());
                writer.println(game.getHero().getProgress());
            } catch (Exception ex) {
                print("Error while saving game: " + ex.getMessage());
            }

        }
    }

    public void loadGame() {
        try (Scanner scanner = new Scanner(new File("save.txt"))) {
            String name = scanner.nextLine();
            int health = Integer.parseInt(scanner.nextLine());
            int exp = Integer.parseInt(scanner.nextLine());
            int progress = Integer.parseInt(scanner.nextLine());
            Hero loadedHero = new Hero(name, health, exp, progress);
            game = new Game(loadedHero);
            print("Game loaded successfully! Welcome back, " + name + "!");
            game.run(loadedHero);
        } catch (Exception ex) {
            print("Error while loading game: " + ex.getMessage());
        }
    }
}