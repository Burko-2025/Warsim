package armour;

public class Platemail extends Armour {
  private int armourAmount = 125;
 private int armourDurabilityFactor = 10; // how much damage to reduce armour points
  private int protectionAmount = 60 ; 
  private int dexCost = 50;
  // calc a damage of 60%

  public Platemail() {
    super("Platemail");
    super.setArmourAmount(armourAmount);
    super.setDexCost(dexCost);
    super.setProtectionAmount(protectionAmount);
  }

  // getters

  // setters
  public void setArmourReduction(int damageAmount) {
    // 10 damage would take away 1 armour points
    this.armourAmount -= damageAmount / armourDurabilityFactor;
  }
} // class