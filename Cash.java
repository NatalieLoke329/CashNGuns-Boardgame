public class Cash extends Card {
   //====variabales=====
  public static final int INVALID_CARD=-4;
  private int value;
  
  //=====private methods=====
  
  // =====constructor=====
  // DEVELOPED BY: JOLIN 
  public Cash(String name, int value){
    super(name);
    this.value=value;
  }
  
  // ====public methods===
  // DEVELOPED BY: JOLIN 
  /* Set the asset of the player with specified value of the cash
   * @param  - current player*/
  public void SpecialFunction(Player p){
    p.SetAsset(this.value);
  }
  
}