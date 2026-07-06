package stadium;

public class Sand extends Stadium {
  private int dexterityCost = randNum.nextInt(3) + 6; // 6 - 9
  private String type = "Sand";
  
  public Sand() {
    super();
    super.setDexterityCost(this.dexterityCost);
    super.setType(this.type);
  } // constructor

  public Sand(int dexterityCost) {
    super();
    super.setDexterityCost(this.dexterityCost);
    super.setType(this.type);
  } // constructor
} // class