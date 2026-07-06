package armour;

public abstract class Armour {
  private String type;
  private int armourAmount;
  private int dexCost;
  private int protectionAmount;

  public Armour(String type) {
    this.type = type;
  } // contructor

  // getters
  public String getType() {
    return this.type;
  }
  public int getArmourAmount() {
    return this.armourAmount;
  }
  public int getDexCost() {
    return this.dexCost;
  }
  public int getProtectionAmount() {
    return this.protectionAmount;
  }
  // setters
  public void setType(String type) {
    this.type = type;
  }
  public void setArmourAmount(int armourAmount) {
    this.armourAmount = armourAmount;
  }
  public void setDexCost(int dexCost) {
    this.dexCost = dexCost;
  }
  public void setProtectionAmount(int protectionAmount) {
    this.protectionAmount = protectionAmount; 
  }

} // class 