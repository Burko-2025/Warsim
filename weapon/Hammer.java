package weapon;

public class Hammer extends Weapon {
  private int baseDamage = 60;
  private int baseDexterityCost = 40;
  private int hitChance = 60;

  public Hammer() {
    super("Hammer");
    super.setDamageAmount(baseDamage);
    super.setDexterityCost(baseDexterityCost);
  } // constructor

  // strike
  public int strike(int attackDexterity, int attackStrength, int strength, int dexterity, int dexCost, int stadiumDexterityCost) {
    int damageAmount = 0;
    int roll = super.randNum.nextInt(100) + 1; 
    roll -= dexterity / 10; // player dexterity BONUS
    roll += this.baseDexterityCost / 10; // weapon dexterity COST
    roll += dexCost / 10; // armour dexterity COST
    roll += stadiumDexterityCost; // stadium dexterity cost
    roll += attackDexterity; // attack type dexterity cost
    

    if(roll <= this.hitChance) { // hit
      damageAmount += (super.randNum.nextInt(strength / 10) + 3);
      damageAmount += this.baseDamage;
      damageAmount += attackStrength;
      
    }

    return damageAmount;
  } // strike
  
} // class