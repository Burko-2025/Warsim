package attack;

import java.util.Random;

public abstract class Attack {
  private String type;     // the amount of health points, hit zero and you are defeated
  private int aStrength;   // the strength you have, used for hit damage bonus
  private int aDexterity; 

   protected Random randNum = new Random();

   public Attack(String type) {
     this.type = type;
   }

   // getters 
   public String getType() {
     return this.type;
   } // getType()

   //getters
   public int getAStrength() {
     return this.aStrength;
   } // getStrength()
   public int getADexterity() {
     return this.aDexterity;
   } // getDexterity() 

    // setters
   public void setAStrength(int strength) {
     this.aStrength = strength;
   } // setStrength()
   public void setADexterity(int dexterity) {
     this.aDexterity = dexterity;
   } // setDexterity()
}