import java.util.Random;

public class CashNGunsSystem {
  public final static int INVALID_CARD_ID=-4;
  public final static int BANG_CARD_ID = 2;
  public final static int CLICK_CARD_ID = 1;
  public final static int SUCCESSFUL= 3;
  public final static int UNSUCCESSFUL=-3;
  public final static int INVALID_PLAYER_ID = -1;
  public final static int INVALID_TARGET_ID=-2;
  public final static int LOST_PLAYER=-5;
  public final static int ACTIVE_PLAYER=5;
  public final static int USED_CARD=-7;
  
  private Card[] tableDeck; 
  private String[] tableDeckName;
  private Card[] cardDeck;
  private Player[] allPlayers;
  private Player currentPlayer;
  private int[][] shooterAndTargetList;
  private int numRound; 
  private Random random;
  private int [] targetList;

  //================== PRIVATE METHODS ====================// 
  
  // DEVELOPED BY: JOLIN  
  /* Determine if the player exist or not 
   * @param playerId - The playerId that is associated with 
   *                   the player you are looking for. 
   * @return         - Returns true if the player exist.
   *                   Returns false otherwise. */
  private boolean isPlayerExist (int playerId){
    for (int i=0;i<allPlayers.length;i++){
      if(allPlayers[i].GetPlayerId()==playerId){
        return true;
      }
    }
    return false;
  }
  
  /*// DEVELOPED BY: JOLIN
   /* Remove a card when the card has used by the player
   /* @param pos - Position of the card */ 
  private void deleteCard(int pos) {
    Card[] temp = new Card[cardDeck.length - 1];
    int counter = 0;
    
    for (int i = 0; i < cardDeck.length; i++) {
      // Copy the array elements except the one at position 'pos'
      if (i != pos) {
        temp[counter] = cardDeck[i];
        counter++;
      }
    }
    
    cardDeck = temp;
  }
  
  // DEVELOPED BY: NATALIE
  /* Remove the old Godfather */
  private void removeGodfather() {
    int oldGodfatherId=GetGodfatherId();
    allPlayers[oldGodfatherId-1].SetGodfather(false);
  }
  
  // DEVELOPED BY: JOLIN
  /* Determine if the specific loots card exist in that round of game
   * @param tableDeckId - the ID that represent the loots        
   * @return - Return true if the card exist 
   *           Return false otherwise */
  private boolean isCardExistInTableDeck(int tableDeckId){
    for(int i=0;i<tableDeck.length;i++){
      if(i==tableDeckId-1){
        return true;
      }
    }
    return false;
  }
  
  //DEVELOPED BY: JOLIN
  /* Determine if the specific loots card is used in that round of game
   * @param tableDeckId - the ID that represent the loots        
   * @return - Return true if the card exist 
   *           Return false otherwise */
  private boolean isTableDeckCardUsed(int tableDeckId) {
    if(tableDeck[tableDeckId-1]==null){
      return true;
    }
    else {
      return false;
    }
  }
  
  //DEVELOPED BY: NATALIE
  /* Store information of the card used and the target of the current player
   * @ param playerId  - id of the current player
   * @ param action id - action card id
   * @ param targetid  - id of current player's target*/
  private void setTargetList(int playerId, int actionId,int targetId){ 
    //store action id and target id at array position playerid-1
    shooterAndTargetList[playerId-1][0]=actionId;
    shooterAndTargetList[playerId-1][1]=targetId;
  }
  
  //=================== CONSTRUCTOR =====================//
  //default constructor
  public CashNGunsSystem () {
  }
  // DEVELOPED BY: NATALIE 
  /* Initialize an array of player objects representing
   * all the players.   
   * Use an array to store the target player numbers for
   * each player. 
   * The current player is set to second player  
   * @param numPlayers - The num of player the user selected */
  public CashNGunsSystem (int numPlayers) {
    cardDeck=new Card[64];
    tableDeck=new Card[8];
    tableDeckName=new String[8];
    random= new Random();
    
    numRound=1;
    //to create card deck
    CreateCardDeck();
    shooterAndTargetList=new int[numPlayers][2];
    allPlayers=new Player[numPlayers];
    //create player
    for(int i=0;i<numPlayers;i++){
      allPlayers[i]=new Player(i+1);
    }
    currentPlayer= allPlayers[0];
    allPlayers[0].SetGodfather(true);
  }
  
  //================== PUBLIC METHODS ====================//
  // DEVELOPED BY: NATALIE
  /* Create a new godfather and card deck for each type of loots */
  public void CreateCardDeck () {
    int counter=0;
    //godfather*1
    cardDeck[counter]=new Godfather("Godfather");
    counter++;
    
    //5k cash*15
    for (int i=0;i<15;i++){
      cardDeck[counter]=new Cash("Cash $5000",5000);
      counter++;
    }
    //10k cash*15
    for (int i=0;i<15;i++){
      cardDeck[counter]=new Cash("Cash $10000",10000);
      counter++;
    }
    //20k cash*15
    for (int i=0;i<15;i++){
      cardDeck[counter]=new Cash("Cash $20000",20000);
      counter++;
    }
    //Diamonds*8
    for (int i=0;i<8;i++){
      cardDeck[counter]=new Diamonds("Diamond");
      counter++;
    }
    //Heal*2
    for (int i=0;i<2;i++){
      cardDeck[counter]=new Heal("Heal");
      counter++;
    }
    //paintings*8
    cardDeck[counter]=new Paintings("Paintings: Mona Lisa");
    cardDeck[counter+1]=new Paintings("Paintings: The Starry Night");
    cardDeck[counter+2]=new Paintings("Paintings: The Kiss");
    cardDeck[counter+3]=new Paintings("Paintings: Almond Blossoms");
    cardDeck[counter+4]=new Paintings("Paintings: The Birth of Venus");
    cardDeck[counter+5]=new Paintings("Paintings: The Scream");
    cardDeck[counter+6]=new Paintings("Paintings: Girl with a Pearl Earring");
    cardDeck[counter+7]=new Paintings("Paintings: The Last Supper");
  }
  
  // DEVELOPED BY: NATALIE
  /* Get a loots card deck for each round of game (total 8th round) */
  public void GetTableDeck() {
    //include godfather card into table deck
    tableDeck[0]=cardDeck[0];
    tableDeckName[0]=cardDeck[0].GetCardName();
    
    for (int i = 1; i < 8; i++) {
      // generate random numbers from 1 to last position of cardDeck
      //+1 cuz position 1 is godfather and every round should have a godfather card
      int randomNumber = random.nextInt(cardDeck.length-1)+1; 
      tableDeck[i] = cardDeck[randomNumber]; 
      tableDeckName[i] = cardDeck[randomNumber].GetCardName();
      
      // Delete card from the array
      deleteCard(randomNumber);    
    } 
  }
  
  //DEVELOPED BY: NATALIE 
  /* Get the name of the loots card deck */
  public void GetTableDeckName(){
    for(int i=0;i<8;i++){
      System.out.println(i+1+" "+tableDeckName[i]);
    }
  }
  
  // DEVELOPED BY: JOLIN 
  /* Display how many action cards does a player have */
  public void ActionCardsInHands() {
    System.out.println("1. Click: " + currentPlayer.GetNumClick() ) ; 
    System.out.println("2. Bang: " + currentPlayer.GetNumBang() ) ; 
  }
  
  // DEVELOPED BY: NATALIE
  /* Determine if the action card is succesfully use or not and save 
   * target into array at the same time
   * @param actionId - action card id (1. Click, 2. Bang)
   *        targetId - id of the target
   * @return         - Returns 3 if the action card can be used  
   *                   Returns -3 if the action card can't be used
   *                   Returns -1 if the card is invalid
   *                   Returns -5 is player has lost*/ 
  public int UseCard (int actionId, int targetId) {
    if(actionId==CLICK_CARD_ID || actionId==BANG_CARD_ID){  
      if(GetCurrPlayerId()!=targetId){
        if (isPlayerExist(targetId)==true){
          if (CheckPlayersStatus(targetId) == ACTIVE_PLAYER) {
            if (currentPlayer.DeleteCard(actionId) == SUCCESSFUL) {
              setTargetList(GetCurrPlayerId (),actionId,targetId);
              return SUCCESSFUL;
            }
            else{
              return UNSUCCESSFUL;
            }
          }
          else {
            return LOST_PLAYER;
          }
          
        }
        else{
          return INVALID_TARGET_ID;
        } 
      }
      else{
        return -10;
      }
    }
    else{
      return INVALID_CARD_ID;
    }
  }
  
  // DEVELOPED BY: NATALIE
  /* Determine and set if the player can or cannot be targetted 
   * @param shooterId - The id of the shooter that needs to change 
   *                    target
   * @param targetId  - The target players number for each player
   * @return          - Returns -5 is player has lost
   *                    Returns -2  target id is invalid
   *                    Returns -1 target id is invalid
   *                    Returns 3 if the action card can be used  
   *                    Returns -3 if the action card can't be used */
  public int ChangeTarget(int shooterId, int targetId) {
    if(shooterId!=targetId){
      if (isPlayerExist(shooterId)) {
        if (isPlayerExist(targetId)) {
          if (CheckPlayersStatus(targetId) == ACTIVE_PLAYER) {
            shooterAndTargetList[shooterId-1][1]=targetId;
            return SUCCESSFUL;
          } 
          else {
            return LOST_PLAYER;
          }
        } 
        else {
          return INVALID_TARGET_ID;
        }
      } 
      else {
        return INVALID_PLAYER_ID;
      }
    }
    else{
      return -10;
    }
  }
  
  /* Get the array list that stores that were aimed by other players
   * in current round
   * @return - returns targetList that stores id of the players that 
   * were targetter*/
  public int[] GetTargetList(){
    targetList=new int[shooterAndTargetList.length];
    
    for(int i=0;i<targetList.length;i++){
      //copy target of each player
      targetList[i]=shooterAndTargetList[i][1];
    }
    return targetList; 
  }
  
  // DEVELOPED BY: NATALIE
  /* Get the godfather player's Id 
   * @return - Returns the playerId if the player is godfather */
  public int GetGodfatherId() {
    for(int i=0;i<allPlayers.length;i++){
      if (allPlayers[i].IsGodfather()==true){
        return allPlayers[i].GetPlayerId();
      }
    }
    return -1;
  }
  
  // DEVELOPED BY: JOLIN 
  /* If the targetted players chooses to surrender  
   * @param yn - The playerId that chooses to surrender */
  public int Surrender(int yn) {
    if(yn=='Y'){
      this.currentPlayer.SetSurrendered(true);
      shooterAndTargetList[GetCurrPlayerId()-1][1]=0; //remove the target from the list
      return SUCCESSFUL;
    }
    else if(yn=='N'){
      this.currentPlayer.SetSurrendered(false);
      return SUCCESSFUL;
    }
    else{
      return UNSUCCESSFUL;
    }
  }
  
  // DEVELOPED BY: JOLIN 
  /* Determine if the player has chosen to surrender or not  
   * @param playerId - The player Id that is associated with 
   *                   the player you are looking for. 
   * @return         - Returns true if the player has chosen to surrender.
   *                   Returns false otherwise. */ 
  public boolean HasSurrendered (int playerId) {
    return allPlayers[playerId-1].GetSurrendered();
  }
  
  // DEVELOPED BY: NATALIE
  /* Determine the players that are shot in current round
   * @return         - Returns array list with id of players that have been shot*/
  public int[] GetFinalShotList() {
    int[] finalShotList=new int[0];
    int[] temp; 
    
    // Loop for all players
    for (int j = 0; j < allPlayers.length; j++) {
      // Check if any player is shot and did not surrender
      if (IsShot(j+1)==true && allPlayers[j].GetSurrendered()==false){
        // Reduce one life
        allPlayers[j].SetHealth(allPlayers[j].GetHealth() - 1);
        // Set back to false for the next round
        allPlayers[j].SetSurrendered(false);
        
        // Increase array size
        temp = new int[finalShotList.length + 1];
        for (int i = 0; i < finalShotList.length; i++) {
          // Copy old data
          temp[i] = finalShotList[i];
        }
        
        // Store the new player's ID that is shot
        temp[finalShotList.length] = j+1;
        finalShotList = temp;
      } 
    }
    
    return finalShotList;
  }
  
  
  // DEVELOPED BY: JOLIN
  /* Determine if the specific player is shot or not 
   * @param playerID - The specific player 
   * @return         - return true if shot 
   *                   return false otherwise */
  public boolean IsShot(int playerId){
    for(int i=0;i<shooterAndTargetList.length;i++){
      //if array first column is bang card
      if (shooterAndTargetList[i][0]==BANG_CARD_ID){
        //if the target id is the player id
        if(shooterAndTargetList[i][1]==playerId){
          return true;
        }
      }
    }
    return false;
  }
  
  //Developed by: NATALIE
  /* To determine if the player has lost or not
   * @param      - player id
   * @return     - return -5 if player has loss
   *             - return 5 is player is still active*/
  public int CheckPlayersStatus(int playerId) {
    if(isPlayerExist(playerId)==true){
      if (allPlayers[playerId-1].GetHealth()==0){
        return LOST_PLAYER;
      }
      else{
        return ACTIVE_PLAYER;
      }
    }
    else{
      return INVALID_PLAYER_ID;
    }
  }
  
  // Developed by: NATALIE 
  /* The loots card deck where players draw from 
   * @param tableDeckId - the Id that represent the loots 
   * @return            - return 3 if successfully draw card 
   *                    - return -4 if the Id is invalid 
   *                    - return -7 if the card is used */
  public int DrawCards (int tableDeckId) {
    //check if card exist
    if(isCardExistInTableDeck(tableDeckId)==true){
      //check if card is used
      if(isTableDeckCardUsed(tableDeckId)==false){
        if(tableDeck[tableDeckId-1] instanceof Godfather){
          removeGodfather();
          tableDeck[tableDeckId-1].SpecialFunction(currentPlayer);
        } 
        else{
          tableDeck[tableDeckId-1].SpecialFunction(currentPlayer);
        }
        //set -7 to used card array
        tableDeck[tableDeckId-1]=null;
        return SUCCESSFUL;
      }   
      else{
        return USED_CARD;
      }
    }
    else{
      return INVALID_CARD_ID;
    }
  }
  
  //DEVELOPED BY: NATALIE 
  /* Determine the player that has the maximum diamond
   * @return - the playerId whom has the maximum diamond */
  public int MaxDiamondsPlayer () {
    int maxDiamonds=0;
    int maxId=UNSUCCESSFUL; //default value
    
    for(int i=1;i<allPlayers.length;i++){
      if(CheckPlayersStatus(i)==ACTIVE_PLAYER){ //ensure that only active players are considered
        int currentDiamonds=allPlayers[i].GetNumDiamonds();
        if(currentDiamonds>maxDiamonds){
          maxDiamonds=currentDiamonds; //update new max diamonds
          maxId=allPlayers[i].GetPlayerId(); //update player with most diamonds
        }
      }
    }
    allPlayers[maxId-1].SetAsset(100000);
    return maxId;
  }
  
  //DEVELOPED BY: NATALIE
  /* Get the current player Id 
   * @return - the current player Id */
  public int GetCurrPlayerId () {
    return this.currentPlayer.GetPlayerId();
  }
  
  //DEVELOPED BY: NATALIE
  /* Get the current player
   * @return - the current player */
  public Player GetCurrPlayer(){
    return this.currentPlayer;
  }

  //DEVELOPED BY: NATALIE 
  /* Switch to the next player */
  public void SwitchPlayer () {
    //keeps adding one if it is not the last player
    if(currentPlayer.GetPlayerId()<allPlayers.length){
      //not the last player
      currentPlayer=allPlayers[currentPlayer.GetPlayerId()];
      if(currentPlayer.HasLost()==true){
        //recursively loop if the player has lost
        SwitchPlayer();
      }
    }
    //last player set bck to first
    else{
      currentPlayer=allPlayers[0];
      if(currentPlayer.HasLost()==true){
        //recursively loop if the player has lost
        SwitchPlayer();
      }
    }
  }

  
  //DEVELOPED BY: NATALIE
  /* Set the current player 
   * @param - playerId */
  public void SetCurrPlayer(int playerId){
    currentPlayer=allPlayers[playerId-1];
  }
  
  // DEVELOPED BY: JOLIN
  /* Set the number of round of the game
   * @param num - number of round of the game */
  public void SetNumRound (int num) {
    this.numRound=num;
  }
  
  // DEVELOPED BY: JOLIN
  /* Get the number of round of the game 
   * @return - return number of round of the game */
  public int GetNumRound (){
    return this.numRound;
  }
  
  //DEVELOPED BY: NATALIE
  /* to check if there is a winner
   * @return      - returns winner player id if there is a winner
   *              - return -3 if there is no winner*/
  public int GetWinnerId() {
    if(this.numRound==8){
      int maxAsset=0;
      int winnerId=UNSUCCESSFUL; //default value if there are not winners 
      
      for(int i=0;i<allPlayers.length;i++){
        if(CheckPlayersStatus(i+1)==ACTIVE_PLAYER){//make sure the player is active
          int currentAsset=allPlayers[i].GetAsset();
          if(currentAsset>maxAsset){
            maxAsset=currentAsset; //update new max asset
            winnerId=allPlayers[i].GetPlayerId(); //update new max player id
          }
        }
      }
      //if there is winner in the game
      if(winnerId!=UNSUCCESSFUL){
        return winnerId;
      }
    } 
    //if there is no winner in the game
    return UNSUCCESSFUL;
  }
  
  //DEVELOPED BY: NATALIE 
  /* Get the number of players for this round of game 
   * @return - return number of players */
  public int GetNumPlayers(){
    return allPlayers.length;
  }
  
  public boolean IsAllPlayersLostCurrentRound(){
    for(int i=0;i<allPlayers.length;i++){
      if(IsShot(i+1)==false && HasSurrendered(i+1)==false){
        return false;
      }
    }
    return true;
  }
  
  public void ResetTargetList(){
    for(int i=0;i<shooterAndTargetList.length;i++){
      for(int j=0;j<shooterAndTargetList[0].length;j++){
        shooterAndTargetList[i][j]=0;
      }
    }
  }
  
}