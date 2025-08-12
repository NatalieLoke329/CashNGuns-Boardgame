public class Godfather extends Card {
  String name;
  
  //============CONSTRUCTOR=============//
  // DEVELOPED BY: JOLIN 
  public Godfather (String name) {
    super(name);
  }
  
  //===========PUBLIC METHODS ==========//
  // DEVELOPED BY: JOLIN 
  /* Set new Godfather for the following round
   * @param  - current player*/
  public void SpecialFunction(Player p) {
    p.SetGodfather(true);
  }
}