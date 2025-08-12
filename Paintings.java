public class Paintings extends Card {
  
  //============CONSTRUCTOR=============//
  // DEVELOPED BY: JOLIN 
  public Paintings(String name) {
    super(name);
  }
  
  //============public method=============//
  //DEVELOPED BY: NATALIE
  /* Set the asset of the player according to the number of paintings obtained
   * @param  - current player*/
  public void SpecialFunction(Player p){
    p.SetNumPaintings();
    if(p.GetNumPaintings()==1){
      p.SetAsset(4000);
    }
    else if(p.GetNumPaintings()==2){
      p.SetAsset(12000);
    }
    else if(p.GetNumPaintings()==3){
      p.SetAsset(30000);
    }
    else if(p.GetNumPaintings()==4){
      p.SetAsset(60000);
    }
    else if(p.GetNumPaintings()==5){
      p.SetAsset(100000);
    }
    else if(p.GetNumPaintings()==6){
      p.SetAsset(150000);
    }
    else if(p.GetNumPaintings()==7){
      p.SetAsset(200000);
    }
    else if(p.GetNumPaintings()==8){
      p.SetAsset(300000);
    }
  }
}