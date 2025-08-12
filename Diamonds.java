public class Diamonds extends Card {
  //============PRIVATE METHODS=========// 
  int value;
  
  //============CONSTRUCTOR=============//
  // DEVELOPED BY: JOLIN 
  public Diamonds (String name) {
    super(name);
  }
  
  //===========PUBLIC METHODS ==========//
  // DEVELOPED BY: JOLIN 
  /* Set the number of diamonds obtained by each player
   * @param  - current player*/
  public void SpecialFunction(Player p) {
    p.SetNumDiamonds();
  }
  
  
}