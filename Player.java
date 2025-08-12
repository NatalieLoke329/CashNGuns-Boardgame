public class Player {
  //====variabales=====
  private int health;
  private int asset; 
  private boolean isGodfather;
  private boolean hasLost;
  private int[] cardInHand;
  private int playerId;
  private int numDiamonds=0;
  private int numPaintings=0;
  private boolean hasSurrendered;
  
  // =====private methods=====
  // DEVELOPED BY: JOLIN 
  private int cardInHandPos(int actionId){
    for(int i=0;i<cardInHand.length;i++){
      if(cardInHand[i]==actionId){
        return i;
      }
    }
    return CashNGunsSystem.INVALID_CARD_ID;
  }
  
  //=====constructor=====
  //DEVELOPED BY: NATALIE
  public Player(int playerId){
    this.playerId=playerId;
    this.health=3;
    this.asset=0;
    this.hasSurrendered=false;
    this.hasLost=false;
    
    cardInHand=new int[8];
    //set 3 bang card
    for(int i=0;i<3;i++){
      cardInHand[i]=CashNGunsSystem.BANG_CARD_ID;
    }
    //set 5 click card
    for(int i=3;i<8;i++){
      cardInHand[i]=CashNGunsSystem.CLICK_CARD_ID;
    }
  }
  
  // ====public methods===
  //DEVELOPED BY: NATALIE
  /* Get the player id 
   * @return- player id*/
  public int GetPlayerId(){
    return this.playerId;
  }
  
  // DEVELOPED BY: JOLIN
  /* Get the number of bang card each player has
   * @return - the number of bang card */
  public int GetNumBang(){
    int num = 0;
    for (int i = 0; i < cardInHand.length; i++) {
      if (cardInHand[i] == CashNGunsSystem.BANG_CARD_ID) {
        num++;
      }
    }
    return num;
  }
  
  // DEVELOPED BY: JOLIN
  /* Get the number of click card each player has
   * @return - the number of click card */
  public int GetNumClick(){
    int num = 0;
    for (int i = 0; i < cardInHand.length; i++) {
      if (cardInHand[i] == CashNGunsSystem.CLICK_CARD_ID) {
        num++;
      }
    }
    return num;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Determine if certain card exist or not 
   * @param num - number of card the player has
   * @return    - Returns true if card does exist 
   *              Return false if card doesn't exist*/
  public boolean IsCardExist(int actionCardId){
    for(int i = 0; i < cardInHand.length; i++) {
      if (cardInHand[i] == actionCardId) {
        return true; 
      }
    }
    return false;
  }
  
  // DEVELOPED BY: NATALIE 
  /* Delete the card using actionId that represent the card
   * @param actionId - the Id that represent different card 
   * @return         - return 3 if card is deleted succesfully
   *                 - return -3 if card does not exist in card array*/ 
  public int DeleteCard(int actionId){
    int[] temp = new int[cardInHand.length-1];
    int counter=0;
    
    //identify if card exist in hand
    if(cardInHandPos(actionId)!=CashNGunsSystem.INVALID_CARD_ID){
      for(int i=0;i<cardInHand.length;i++){
        //copy array if not the position of card used
        if(i!=cardInHandPos(actionId)){
          temp[counter]=cardInHand[i];
          counter++;
        }
      }
      cardInHand=temp;
      return CashNGunsSystem.SUCCESSFUL;
    }
    else{
      return CashNGunsSystem.UNSUCCESSFUL;
    }
  }
  
  // DEVELOPED BY: JOLIN 
  /* Set new health of the player
   * @param  - player's new health*/
  public void SetHealth(int newHealth){
    this.health=newHealth;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Get current health of the player
   * @return - player's current health*/
  public int GetHealth(){
    return this.health;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Recover the health of the player to 3 if a Hal Card is draw*/
  public void RecoverHealth(){
    this.health=3;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Set and add up the asset of the player
   * @param - amount of asset that should be added to*/
  public void SetAsset (int value){
    this.asset+=value;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Get asset of the player
   * @return - Player's asset*/
  public int GetAsset(){
    return this.asset;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Set the number of diamonds that the player obtained*/
  public void SetNumDiamonds(){
    this.numDiamonds++;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Get the number of diamonds the player obtained
   * @return - number of diamonds owned by the player*/
  public int GetNumDiamonds(){
    return this.numDiamonds;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Set the number of paintings that the player obtained*/
  public void SetNumPaintings(){
    this.numPaintings++;
  }
  
  // DEVELOPED BY: JOLIN 
  /* Get the number of paintings the player obtained
   * @return - number of [aintings owned by the player*/
  public int GetNumPaintings(){
    return this.numPaintings; 
  }
  
  // DEVELOPED BY: JOLIN 
  /* To check if the player is Godfather()
   * @ return - true if the player is Godfather in this round
   *          - false if the player is not Godfather in this round*/
  public boolean IsGodfather(){
    return this.isGodfather;
  }
  
  // DEVELOPED BY: NATALIE 
  /* Set the status of the player if the player is or is not the godfather
   * @ param - status of the player*/
  public void SetGodfather(boolean status){
    this.isGodfather=status;
  }
  
  public void SetSurrendered(boolean status){
    this.hasSurrendered=status;
  }
  
  public boolean GetSurrendered(){
    return this.hasSurrendered;
  }
 
  public boolean HasLost(){
    if(this.health==0){
      this.hasLost=true;
    }
  return this.hasLost;
  }
}