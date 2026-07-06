package utility;

import warrior.*;
import weapon.*;
import armour.*;
import stadium.*;

public class Ink {
  // ANSI escape codes
  public static final String RESET = "\u001B[0m";
  public static final String BLACK = "\u001B[30m"; // not really black
  public static final String RED = "\u001B[31m";
  public static final String GREEN = "\u001B[32m";
  public static final String YELLOW = "\u001B[33m";
  public static final String BLUE = "\u001B[34m";
  public static final String PURPLE = "\u001B[35m";
  public static final String CYAN = "\u001B[36m";
  public static final String WHITE = "\u001B[37m";

  public Ink() {} // zero-arg constructor

  public void welcome() {
    System.out.println(CYAN + "**********************************");
    System.out.println("** Welcome to the Warsim 2025!  **");
    System.out.println("**********************************" + RESET);
  } // welcome()

  public void warriorMenu() {
    System.out.println(BLUE + "\n**==**==**==**==**==**==**==**==**");
    System.out.println("** Select your warrior...       **" + RESET);
    System.out.println(YELLOW + "** 1) Human                     **" + RESET);
    System.out.println(GREEN + "** 2) Elf                       **" + RESET);
    System.out.println(RED + "** 3) Orc                       **" + RESET);
    System.out.println(BLUE + "**==**==**==**==**==**==**==**==**\n" + RESET);
  } // warriorMenu()

  public void weaponMenu() {
    System.out.println(BLUE + "\n**==**==**==**==**==**==**==**==**");
    System.out.println("** Select your weapon...        **" + RESET);
    System.out.println(YELLOW + "** 1) Dagger                    **" + RESET);
    System.out.println(GREEN + "** 2) Sword                     **" + RESET);
    System.out.println(PURPLE + "** 3) Hammer                    **" + RESET);
    System.out.println(RED + "** 4) Axe                       **" + RESET);
    System.out.println(BLUE + "**==**==**==**==**==**==**==**==**\n" + RESET);
  } // weaponMenu()

  public void armourMenu() {
    System.out.println(BLUE + "\n**==**==**==**==**==**==**==**==**");
    System.out.println("** Select your armour...        **" + RESET);
    System.out.println(YELLOW + "** 1) Leather                   **" + RESET);
    System.out.println(GREEN + "** 2) Chainmail                 **" + RESET);
    System.out.println(RED + "** 3) Platemail                 **" + RESET);
    System.out.println(BLUE + "**==**==**==**==**==**==**==**==**\n" + RESET);
  } // armourMenu()

  public void attackMenu() {
    System.out.println(BLUE + "\n**==**==**==**==**==**==**==**==**");
    System.out.println("** Choose your attack:          **" + RESET);
    System.out.println(YELLOW + "** 1) Normal                    **" + RESET);
    System.out.println(GREEN + "** 2) Heavy                     **" + RESET);
    System.out.println(PURPLE + "** 3) Extreme                   **" + RESET);
    System.out.println(BLUE + "**==**==**==**==**==**==**==**==**\n" + RESET);
  } // attackMenu()

  public void stadiumMenu() {
    System.out.println(BLUE + "\n**==**==**==**==**==**==**==**==**");
    System.out.println("** Select the stadium...        **" + RESET);
    System.out.println(YELLOW + "** 1) Ground                    **" + RESET);
    System.out.println(GREEN + "** 2) Hill                      **" + RESET);
    System.out.println(PURPLE + "** 3) Sand                      **" + RESET);
    System.out.println(BLUE + "**==**==**==**==**==**==**==**==**\n" + RESET);
  } // stadiumMenu()
  //public void printTurnResults(String attacker, int damage, String defender, Warrior warrior) {
  //  System.out.printf("%s hits for %d points, %s has %d health remaining...%n",
  //   attacker, damage, defender, warrior.getHealth());
  //}

  public void attackResult(float damage, Warrior warrior, String who) {
    if(damage > 0) {
      System.out.printf(GREEN + "%n%s %s HITS for %.0f points!%n", who, warrior.getType(), damage);
      System.out.printf("%.0f health points removed from other player!%n", damage);
      System.out.printf("%d health points remain for %s!%n" + RESET, warrior.getHealth(), who);
      System.out.println();
    }
    else {
      // System.out.println(RED + "This text is red!" + RESET);
      System.out.printf(RED + "%n%s %s MISSES!%n", who, warrior.getType());
      System.out.printf("%d health points remain!%n" + RESET, warrior.getHealth());
    }
  } // attackResult()

  public void printWarriorStats(Warrior player, Weapon pWeapon, Armour pArmour,
    Warrior enemy, Weapon eWeapon, Armour eArmour, Stadium stadium) {
    System.out.println(BLUE + "\n====================================");
    System.out.printf("Player(%s) STATS:%n", player.getType());
    System.out.printf("== Weapon(%s) Armour(%s)%n", pWeapon.getType(), pArmour.getType());
    System.out.printf("== Health      %12d%n", player.getHealth());
    System.out.printf("== Strength    %12d%n", player.getStrength());
    System.out.printf("== Dexterity   %12d%n", player.getDexterity());
    System.out.printf("== Stadium     %12s%n", stadium.getType());
    System.out.println("====================================");
    System.out.println("====================================");
    System.out.printf("Enemy(%s) STATS:%n", enemy.getType());
    System.out.printf("== Weapon(%s) Armour(%s)%n", eWeapon.getType(), eArmour.getType());
    System.out.printf("== Health      %12d%n", enemy.getHealth());
    System.out.printf("== Strength    %12d%n", enemy.getStrength());
    System.out.printf("== Dexterity   %12d%n", enemy.getDexterity());
    System.out.printf("== Stadium     %12s%n", stadium.getType());
    System.out.println("====================================\n" + RESET);
  } // printWarriorStats()
   
} // class