package stadium;

public class Hill extends Stadium {
  private int dexterityCost = randNum.nextInt(3) + 3; // 3 - 5
  private String type = "Hill";
  
  public Hill() {
    super();
    super.setDexterityCost(this.dexterityCost);
    super.setType(this.type);
  } // constructor

  public Hill(int dexterityCost) {
    super();
    super.setDexterityCost(this.dexterityCost);
    super.setType(this.type);
  } // constructor
} // class