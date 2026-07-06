
import utility.*;
import warrior.*;
import weapon.*;
import armour.*;
import attack.*;
import stadium.*;

import java.util.Random;

public class Battle {
  // object creation
  private static Random randNum = new Random();
  private static Ink ink = new Ink();
  private static Validator val = new Validator();
  private static Warrior player;
  private static Weapon pWeapon;
  private static Armour pArmour;
  private static Attack pAttack;
  private static Stadium stadium;
  private static Warrior enemy;
  private static Weapon eWeapon;
  private static Armour eArmour;
  private static Attack eAttack;

  public static final String RESET = "\u001B[0m";
  public static final String BLACK = "\u001B[30m"; // not really black
  public static final String RED = "\u001B[31m";
  public static final String GREEN = "\u001B[32m";
  public static final String YELLOW = "\u001B[33m";
  public static final String BLUE = "\u001B[34m";
  public static final String PURPLE = "\u001B[35m";
  public static final String CYAN = "\u001B[36m";
  public static final String WHITE = "\u001B[37m";

  // variables
  private static boolean isPlayerTurn = true;
  private static boolean gameOver = false;
  private static float damageAmount;
  
  private static int warTypes = 3; // the number of warrior types
  private static int wepTypes = 4; // the number of weapon types
  private static int armTypes = 3; // the number of armour types
  private static int attackTypes = 3; // the number of attack types
  private static int stadiumTypes = 3; // the number of stadium types

  public static void main(String[] args) {
     ink.welcome();
     gameSetup();

     //================================>>
     //=== Main game loop ==>>
     while(!gameOver) {
 
      if(isPlayerTurn) { // player's turn
         ink.attackMenu();
        int attPick = val.validatePick(attackTypes);
        createAttack("Player", attPick);
        
         // strike the enemy
         damageAmount = pWeapon.strike(pAttack.getADexterity(), pAttack.getAStrength(), 
            player.getStrength(), player.getDexterity(), pArmour.getDexCost(), stadium.getDexterityCost());
                    // 50 *= .60 = 20 damage
         damageAmount *= ((float)eArmour.getProtectionAmount() / 100);
         ink.attackResult(damageAmount, player, "Player");      
         if(damageAmount > 0) { // hit!
           enemy.reduceHealth(damageAmount);
           // check to see if the enemy is defeated
           if(enemy.getHealth() <= 0) {
             System.out.println(BLUE + "**************************************** ");
             System.out.println("**          Player Wins!              **");
             System.out.printf("**  Enemy has zero health remaining!  **%n");
             System.out.println("**************************************** " + RESET);             
             System.out.printf(CYAN + "%n**************************************** %n");             
             System.out.println("**   Game Over! Thanks for playing!   **");
             System.out.println("**************************************** " + RESET);
             gameOver = true;
             
           }
         }
        

         damageAmount = 0; // reset damage amount for next turn
        }
       else { // enemy's turn
         int attPick = 0; // reset attack pick
         attPick = randNum.nextInt(3) + 1;
         createAttack("Enemy", attPick);
         System.out.println("Enemy attack type: " + eAttack.getType());
         damageAmount = eWeapon.strike(
         eAttack.getADexterity(), eAttack.getAStrength(), enemy.getStrength(), enemy.getDexterity(), eArmour.getDexCost(), stadium.getDexterityCost());
                    // 60 - 40 = 20 damage remains
         damageAmount *= ((float)pArmour.getProtectionAmount() / 100);
         ink.attackResult(damageAmount, enemy, "Enemy");         
         // apply the damage to the player
         if(damageAmount > 0) { // hit!
           player.reduceHealth(damageAmount);
           // check to see if the enemy is defeated
           if(player.getHealth() <= 0) {
             System.out.println(BLUE + "***************************************** ");
             System.out.println("**             Enemy Wins!             **");
             System.out.printf("**  Player has zero health remaining!  **%n");
             System.out.println("***************************************** " + RESET);
             System.out.printf(CYAN + "%n***************************************** %n");
             System.out.println("**   Game Over! Thanks for playing!    **");
             System.out.println("***************************************** " + RESET);
             gameOver = true;
            
           }
         }
         

         damageAmount = 0; // reset damage amount for next turn
       } // else 
       
       isPlayerTurn = !isPlayerTurn; // toggles whos turn it is
      if (gameOver) {
        // ask them if they would like to play again?
        int answer = val.validatePlayAgain();
        if(answer == 1) {
          resetGame();
          ink.welcome();
          gameSetup(); // reset the game
        }
        else { // they said No to play again
          // do nothing
        }
      } // gameOver if      
      } // while
    }   
  
    // main()
 private static void resetGame() {
    // resetting all the needed objects and vars
    player = null;
    enemy = null;
    pWeapon = null;
    eWeapon = null;
    pArmour = null;
    eArmour = null;
    stadium = null;
    pAttack = null;
    eAttack = null;

    gameOver = false;
    isPlayerTurn = true;

    damageAmount = 0;
  } // resetGame() 
  ///////////////////////
  // helper methods
  private static void gameSetup() {
    ////////////////////////////
     /// PLAYER CREATION ////////

     //============================================>>
     //=== Warrior selection/creation ==>>
     ink.warriorMenu(); // prints the Warrior selection menu
     int warPick = val.validatePick(warTypes);
     createWarrior("Player", warPick);

     //============================================>>
     //=== Weapon selection/creation ==>>
     ink.weaponMenu(); // prints the Weapon selection menu
     int wepPick = val.validatePick(wepTypes);
     createWeapon("Player", wepPick);

     //============================================>>
     //=== Armour selection/creation ==>>
     ink.armourMenu(); // prints the Armour selection menu
     int armPick = val.validatePick(armTypes);
     createArmour("Player", armPick);

      //============================================>>
      //=== Stadium selection/creation ==>>
     ink.stadiumMenu(); // prints the Stadium selection menu
     int staPick = val.validatePick(stadiumTypes);
     createStadium("Player", staPick);

      //============================================>>
      //=== Attack selection/creation ==>>
      ink.attackMenu(); // prints the Attack selection menu
      //attPick = randNum.nextInt(3) + 1;
      //createAttack("Enemy", attPick);

     ///////////////////////////
     /// ENEMY CREATION ////////

     //============================================>>
     //=== Warrior selection/creation ==>>
     warPick = randNum.nextInt(3) + 1;
     createWarrior("Enemy", warPick);

     //============================================>>
     //=== Weapon selection/creation ==>>
     wepPick = randNum.nextInt(3) + 1;
     createWeapon("Enemy", wepPick);

     //============================================>>
     //=== Armour selection/creation ==>>
     armPick = randNum.nextInt(3) + 1;
     createArmour("Enemy", armPick);

      //============================================>>
      //=== Stadium selection/creation ==>>
      staPick = stadiumTypes;
    
      //=============================================>>
      //=== Attack selection/creation ==>>


     // print the player and enemy stats
     ink.printWarriorStats(player, pWeapon, pArmour, enemy, eWeapon, eArmour, stadium);
  }
  private static void createWarrior(String who, int choice) {
    switch (choice) {
      case 1: // human
        if(who.equals("Player"))
          player = new Human();
        else 
          enemy = new Human();
        break;
      case 2: // elf
        if(who.equals("Player"))
          player = new Elf();
        else 
          enemy = new Elf();
        break;
      case 3: // orc
        if(who.equals("Player"))
          player = new Orc();
        else 
          enemy = new Orc();
        break;
    
      default:
        System.out.println("oops!");
        break;
    }
  } // createWarrior()

  private static void createWeapon(String who, int choice) {
    switch (choice) {
      case 1: // dagger
        if(who.equals("Player"))
          pWeapon = new Dagger();
        else
          eWeapon = new Dagger();
        break;
      case 2: // sword
        if(who.equals("Player"))
          pWeapon = new Sword();
        else
          eWeapon = new Sword();
        break;
      case 3: // hammer
        if(who.equals("Player"))
          pWeapon = new Hammer();
        else
          eWeapon = new Hammer();
        break;
      case 4: // axe
        if(who.equals("Player"))
          pWeapon = new Axe();
        else
          eWeapon = new Axe();
        break;        
     
      default:
        System.out.println("oops!");
        break;
    }
  } // createWeapon()

  private static void createArmour(String who, int choice) {
    switch (choice) {
      case 1: // leather
        if(who.equals("Player"))
          pArmour = new Leather();
        else 
          eArmour = new Leather();
        break;
      case 2: // chainmail
        if(who.equals("Player"))
          pArmour = new Chainmail();
        else 
          eArmour = new Chainmail();
        break;
      case 3: // platemail
        if(who.equals("Player"))
          pArmour = new Platemail();
        else 
          eArmour = new Platemail();
        break;
    
      default:
        System.out.println("oops!");
        break;
    }
  } // createArmour()
  private static void createStadium(String who, int choice) {
    switch (choice) {
      case 1: // ground
        if(who.equals("Player"))
          stadium = new Ground();
        break;
      case 2: // hill
        if(who.equals("Player"))
          stadium = new Hill();
        break;
      case 3: // sand
        if(who.equals("Player"))
          stadium = new Sand();;
        break;
    
      default:
        System.out.println("oops!");
        break;
    }
  } // createStadium()
  private static void createAttack(String who, int choice) {
    switch (choice) {
      case 1: // normal
        if(who.equals("Player"))
          pAttack = new Normal();
        else
          eAttack = new Normal();
        break;
      case 2: // heavy
        if(who.equals("Player"))
          pAttack = new Heavy();
        else
          eAttack = new Heavy();
        break;
      case 3: // extreme
        if(who.equals("Player"))
          pAttack = new Extreme();
        else
          eAttack = new Extreme();
        break;

      default:
        System.out.println("oops!");
        break;
    }
  } // createAttack()
} // class