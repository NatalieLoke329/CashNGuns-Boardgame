public abstract class Card{
  //====variabales=====
  public static final int INVALID_CARD=-4;
  private String name;
  
  //=====private methods=====
  
  // =====constructor=====
  // DEVELOPED BY: JOLIN 
  public Card(){
  }
  
  // DEVELOPED BY: JOLIN 
  public Card(String name){
    this.name=name;
  }
  
  // ====public methods===
  // DEVELOPED BY: JOLIN 
  /* Get Card Name
   * @return - name of the card*/
  public String GetCardName(){
    return name;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Get Card Name
   * @param  - current player*/
  public abstract void SpecialFunction(Player p);
}