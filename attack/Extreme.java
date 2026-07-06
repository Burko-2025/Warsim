package attack;

public class Extreme extends Attack {
  private int strengthBonus = 15;  
  private int dexterityLoss = 15;

  public Extreme() {
    super("Extreme");

    super.setAStrength((this.strengthBonus)+ 1);
    super.setADexterity((this.dexterityLoss) +1);
  }
} // class Extreme