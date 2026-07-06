package attack;

public class Normal extends Attack {
  private int strengthBonus = 5;  
  private int dexterityLoss = -5;

  public Normal() {
    super("Normal");

    super.setAStrength((this.strengthBonus)+ 1);
    super.setADexterity((this.dexterityLoss));
  }
} // class Normal
