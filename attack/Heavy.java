package attack;

public class Heavy extends Attack {
  private int strengthBonus = 10;  
  private int dexterityLoss = 8;

  public Heavy() {
    super("Heavy");

    super.setAStrength((this.strengthBonus)+ 1);
    super.setADexterity((this.dexterityLoss) + 1);
  }
} // class Heavy