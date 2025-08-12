public class Displayer {
   //====variabales=====
   //private CashNGunsSystem gs;
   
   //  =====private methods=====
   
   //  =====constructor=====
   public Displayer (){
   }
   
   //====public methods===
   //DEVELOPED BY: NATALIE
   /* display the header for the game in main menu*/
   public void GameHeader(){
      System.out.println("+--^----------,--------,-----,--------^-,");                           
      System.out.println("| |||||||||   `--------'     |          O");
      System.out.println("`+---------------------------^----------|");
      System.out.println("  \\_,---------,---------,--------------'");
      System.out.println("     / XXXXXX /'|       /'        ___ __ _  ___ _             _ __        __ _ _   _ _ __   ___ ");    
      System.out.println("    / XXXXXX /  \\    /'         / __/ _` |/ __|| |__        |  _  |      / _` | | | | _   |/ __| ");
      System.out.println("   / XXXXXX /`-------'         | (_| (_| |\\__ \\|  _  \\      | | | |     | (_| | |_| | | | |\\_  \\");
      System.out.println("  / XXXXXX /                    \\___\\__,_||___/|_| |_|      |_| |_|      \\____|\\__,_|_| |_| ___/");
      System.out.println(" (________(                                                               |___/    ");                
      System.out.println("  `------' ");   
   }
   
   
//DEVELOPED BY: JOLIN 
   /* Display the rules*/
   public void DisplayRules(){
      System.out.println("                                         Welcome to CASH N GUNS!!!                                            "); 
      System.out.println("                                    Try to have much assests as you can                                       ");
      System.out.println("                                       and STAY ALIVE to win the game                                         ");
      System.out.println("       ");
      System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=   ");
      System.out.println("                                                  RULES:                                                      ");
      System.out.println("                                1. Select your desired num of players.                                        ");
      System.out.println("                           2. Each player gets 5 click cards and 3 bang cards.                                ");
      System.out.println("                     'Click card' = nothing happens ; 'Bang' card = wound the targetted player                ");
      System.out.println("       ");
      System.out.println("                                 3. You must hold another player at gunpoint.                                 ");
      System.out.println("                           4. The Godfather can order any player to change their target.                      ");
      System.out.println("                          5. You can choose to give up or persist in this round of game.                      ");
      System.out.println("       ");                                 
      System.out.println("       ");
      System.out.println("                                              X for Yes ; O for No                                            ");
      System.out.println("          -----------------------------------------------------------------------------------------           ");                              
      System.out.println("          |  TARGETTED  |   GIVE UP   |   PERSIST   |   CLICK   |   BANG   |   LOOTS  |  WOUNDED  |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           "); 
      System.out.println("          |      X      |      O      |      X      |     X     |     O    |     X    |     O     |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           "); 
      System.out.println("          |      X      |      X      |      O      |     X     |     O    |     O    |     O     |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           ");
      System.out.println("          |      X      |      O      |      X      |     O     |     X    |     O    |     X     |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           ");
      System.out.println("          |      X      |      X      |      O      |     O     |     X    |     O    |     O     |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           ");
      System.out.println("          |      O      |      O      |      O      |     O     |     O    |     X    |     O     |           ");
      System.out.println("          -----------------------------------------------------------------------------------------           ");
      System.out.println("        ");
      System.out.println("                   6. Giving up guarantees that you won't be wounded but you can't share the loot.            ");
      System.out.println("                      7. If the shooter players reveal their action card to be 'Bang' card,                   ");
      System.out.println("                               the targetted players that persist will get a wound.                           "); 
      System.out.println("                             8. Players without wounds take turns sharing the loots.                          "); 
      System.out.println("       ");
      System.out.println("                         9. The 'Godfather card' is among the loot cards at each round.                       ");
      System.out.println("                            10. Whoever chooses it becomes the Godfather next round.                          ");
      System.out.println("               11. Whoever has the maximum numbers of diamonds will get an extra 100k of asset.               ");
      System.out.println("                         12. Collecting more paintings will multiply your assets.                             "); 
      System.out.println("       ");
      System.out.println("                                      The game ends after 8 rounds.                                           ");
      System.out.println("        The person alive with the most assets wins; in case of a tie, the player with the most wounds wins.   ");
      System.out.println("     If there's only one player left alive at any point in the game, that player automatically wins the game. ");
   }
   
   // DEVELOPED BY: JOLIN 
   /* Display the aim (other player) of each player 
    * @param - CashNGunsSystem*/
   public void ShowTarget(CashNGunsSystem gs){
     System.out.println("");
     System.out.println("Target List");
     System.out.println("================================================================");
     int[] arrayList=gs.GetTargetList();
     for(int i=0;i<arrayList.length;i++){
       if(arrayList[i]!=0){
         System.out.println("Player "+(i+1)+" aims at Player "+arrayList[i]);
       }
     }
   }
   
   // DEVELOPED BY: JOLIN 
    /* Display the health and asset of the player
     * @param CashNGunsSystem - Display the result from the method
     *                          GetLeaderBoard at another class 
     *                          (CashNGunsSystem) */
   public void DisplayPlayerStatus(CashNGunsSystem gs){
     System.out.println("Health: "+gs.GetCurrPlayer().GetHealth()+"                       Asset: "+gs.GetCurrPlayer().GetAsset());
   }
   
}