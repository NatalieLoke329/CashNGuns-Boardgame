public class Heal extends Card {

  //============CONSTRUCTOR=============//
  public Heal(String name) { 
    super(name);
  }
  
  //============public method=============//
  // DEVELOPED BY: JOLIN 
  /* Set the health of player to 3
   * @param  - current player*/
  public void SpecialFunction(Player p){
    p.RecoverHealth();
  }
}