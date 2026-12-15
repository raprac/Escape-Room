import java.util.Scanner;

/**
- Create an escape room game where the player must navigate
- to the other side of the screen in the fewest steps, while
- avoiding obstacles and collecting prizes.
 */
public class EscapeRoom {
  public static void main(String[] args) {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpright", "jump right", "jumpleft", "jump left", "jl",
    "jumpup", "jump up", "ju", "jumpdown", "jump down", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play) {
      System.out.print("Enter a command: (left, right, up, down, jump up, jump down, jump left, jump right, pickup, quit, replay) "); 
      String nextline = in.nextLine().toLowerCase().trim();
      if (nextline.equals("right") || nextline.equals("r")) { 
        if (game.isTrap(m, 0)) { 
          score += game.springTrap(m, 0);
        }
        score += game.movePlayer(m, 0);
      }
      else if (nextline.equals("left") || nextline.equals("l")) {
        if (game.isTrap(-m, 0)) {
          score += game.springTrap(-m, 0);
        } 
        score += game.movePlayer(-m, 0);
      }
      else if (nextline.equals("up") || nextline.equals("u")) {
        if (game.isTrap(0, -m)) {
          score += game.springTrap(0, -m);
        }
        score += game.movePlayer(0, -m);
      }
      else if (nextline.equals("down") || nextline.equals("d")) {
        if (game.isTrap(0, m)) {
          score += game.springTrap(0, m);
        }
        score += game.movePlayer(0, m);
      } 
      else if (nextline.equals("jumpright") || nextline.equals("jump right") || nextline.equals("jr")) {
        score += game.movePlayer(2 * m, 0);
      } 
      else if (nextline.equals("jumpleft") || nextline.equals("jump left") || nextline.equals("jl")) {
        score += game.movePlayer(-2 * m, 0);
      } 
      else if (nextline.equals("jumpup") || nextline.equals("jump up") || nextline.equals("ju")) {
        score += game.movePlayer(0, -2 * m);
      } 
      else if (nextline.equals("jumpdown") || nextline.equals("jump down") || nextline.equals("jd")) {
        score += game.movePlayer(0, 2 * m);
      } 
      else if (nextline.equals("pickup") || nextline.equals("p")) {
        score += game.pickupPrize();
      } 
      else if (nextline.equals("help") || nextline.equals("?")) {
        System.out.println("Valid commands:");
        for (String cmd : validCommands) {
          System.out.print(cmd + " ");
        }
        System.out.println();
      }
      else if (nextline.equals("replay")) { 
        System.out.println("Current score=" + score + ", steps=" + game.getSteps());
        System.out.println("Replaying game");
        score += game.replay();
      }
      else if (nextline.equals("quit") || nextline.equals("q")) { 
        System.out.println("Quitting this game!"); 
        play = false;
      } 
      else {
        System.out.println("This is an invalid command! -5 points.");
        score -= 5;
      }
    }
    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
    in.close();
  }
}