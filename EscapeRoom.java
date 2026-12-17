import java.util.Scanner;

public class EscapeRoom {
  public static void main(String[] args) {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI(); //object game from the gameGUI class initialized
    game.createBoard();

    // Sets up the main game functions [scoring and direction]
    int m = 60; 
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpright", "jump right", "jumpleft", "jump left", "jl",
    "jumpup", "jump up", "ju", "jumpdown", "jump down", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"}; //List of commands user can access 
  
    // Initializes a count for traps that you ran into, and sets play to True (what keeps the game going)
    boolean play = true;
    int trap_count = 0;
    while (play) { //While user still wanted to play, the game will repeat over and over again 
      System.out.print("Enter a command: (left, right, up, down, jump up, jump down, jump left, jump right, pickup, quit, replay) "); 
      String nextline = in.nextLine().toLowerCase(); //Takes in input 
      /*
      Within this if-elif-else statement, plays have option to go any of teh four directions, and score will be incremented for movement. If there 
      was a trap located in the place, then will increment trap_count and count the trap into the score., but otherwise continues on
      */
      if (nextline.equals("right") || nextline.equals("r")) { 
        if (game.isTrap(m, 0)) { 
          System.out.print("You encountered a trap");
          score += game.springTrap(m, 0);
          trap_count++;
        }
        score += game.movePlayer(m, 0);
      }
      else if (nextline.equals("left") || nextline.equals("l")) {
        if (game.isTrap(-m, 0)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(-m, 0);
          trap_count++;
        } 
        score += game.movePlayer(-m, 0);
      }
      else if (nextline.equals("up") || nextline.equals("u")) {
        if (game.isTrap(0, -m)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(0, -m);
          trap_count++;
        }
        score += game.movePlayer(0, -m);
      }
      else if (nextline.equals("down") || nextline.equals("d")) {
        if (game.isTrap(0, m)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(0, m);
          trap_count++;
        }
        score += game.movePlayer(0, m);
      } 
      //Jump ability: two instead of one but can't jump above walls
      else if (nextline.equals("jumpright") || nextline.equals("jump right") || nextline.equals("jr")) {
        if (game.isTrap(m, 0)) { 
          System.out.print("You encountered a trap");
          score += game.springTrap(m, 0); 
          trap_count++;
        }
        score += game.movePlayer(2 * m, 0);
      } 
      else if (nextline.equals("jumpleft") || nextline.equals("jump left") || nextline.equals("jl")) {
        if (game.isTrap(-m, 0)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(-m, 0);
          trap_count++;
        } 
        score += game.movePlayer(2 * -m, 0);
      } 
      else if (nextline.equals("jumpup") || nextline.equals("jump up") || nextline.equals("ju")) {
        if (game.isTrap(0, -m)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(0, -m);
          trap_count++;
        }
        score += game.movePlayer(0, 2 *-m);
      } 
      else if (nextline.equals("jumpdown") || nextline.equals("jump down") || nextline.equals("jd")) {
        if (game.isTrap(0, m)) {
          System.out.print("You encountered a trap");
          score += game.springTrap(0, m);
          trap_count++;
        }
        score += game.movePlayer(0, 2 * m); //Goes twice the amount
      } 
      //When the user is above the prize, allows the ability to pick it up
      else if (nextline.equals("pickup") || nextline.equals("p")) {
        score += game.pickupPrize();
      } 
      else if (nextline.equals("help") || nextline.equals("?")) { //shows the commands of the game
        System.out.println("Valid commands:");
        for (String cmd : validCommands) {
          System.out.print(cmd + " ");
        }
        System.out.println();
      }
      else if (nextline.equals("replay")) {  
        System.out.println("Current score=" + score + ", steps=" + game.getSteps());
        System.out.println("Replaying game");
        score += game.replay(); //has the game restart from the beginning
      }
      else if (nextline.equals("quit") || nextline.equals("q")) { 
        System.out.println("Quitting this game!"); 
        play = false; //quits the game
      } 
      else {
        //If there is an invalid command type, automatically lose 5 points
        System.out.println("This is an invalid command! -5 points.");
        score -= 5;
      }
    }
    score += game.endGame(); //Applies point adjustments such as penalties and bonuses to score
    //end
    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
    System.out.println("Traps=" + trap_count);
    in.close();
  }
}
