import java.util.Scanner;

public class CashNGunsMain{
  public static void main (String [] args){
    Scanner input= new Scanner (System.in);
    Displayer dp=new Displayer();
    CashNGunsSystem gs;
    int numRound=1;
    int numPlayers;
    
    dp.GameHeader();
    //get number of players
    //loop if option is invalid
    
    while(true){
      System.out.println("=========================================================================================================");
      System.out.println("                                              MAIN");
      System.out.println("=========================================================================================================");
      System.out.println("1. Start game");
      System.out.println("2. Game rules");
      int option1=input.nextInt();
      
      if(option1==1){
        break;
      }
      else if(option1==2){
        dp.DisplayRules();
        System.out.println("");
      }
      else{
        System.out.println("WARNING: invalid option");
      }
    }
    
    //loop until the number of players are allowed
    while(true){
      System.out.print("Number of Players(min. 4 players, max. 6 players):");
      numPlayers=input.nextInt();
      if (numPlayers>=4 && numPlayers<=6){
        gs= new CashNGunsSystem(numPlayers);
        break;
      }
      else{
        System.out.println("WARNING: Invalid number of players entered!");
        System.out.println("");
      } 
    }
    
    boolean result3=true;
    while(result3){
      gs.GetTableDeck();
      System.out.println("");
      System.out.println("Round #"+gs.GetNumRound());
      System.out.println("==================================");
      System.out.println("              LOOTS");
      System.out.println("==================================");
      gs.GetTableDeckName();
      
      //loop for other players
      //use action card
      boolean result=true;
      boolean result2=true;
      
      
      gs.SetCurrPlayer(1); //set player 1 as first player every round
      int playerStatus=gs.CheckPlayersStatus(1);
      //if player 1 has lost switch player until get player that is alive
      if(playerStatus==CashNGunsSystem.LOST_PLAYER){
        gs.SwitchPlayer();
      }
      //begining of result2: loop to switch player
      while(result2){  
        //loop if use card and set target is not succcessful
        while(result){
          System.out.println("");
          System.out.println("=========================================================");
          System.out.println("Player #"+gs.GetCurrPlayerId()+"'s turn");
          System.out.println("=========================================================");
          System.out.println("Action Cards in Hands:");
          gs.ActionCardsInHands();
          dp.DisplayPlayerStatus(gs);
          System.out.print("Play Action Card ID (1.Click/2.Bang):");
          int actionCardId=input.nextInt();
          System.out.print("Target Player:");
          int target=input.nextInt();
          int actionCardResult=gs.UseCard(actionCardId, target);
          
          //if success break out of loop, not success cotinue looping
          if(actionCardResult==CashNGunsSystem.SUCCESSFUL){
            //if it is the last player's turn
            if (gs.GetCurrPlayerId()==numPlayers){
              gs.SwitchPlayer();//switch player back to player 1
              result=false; //break from the invalid loop
            }
            else{
              gs.SwitchPlayer(); //switch player
            }
          }
          else if(actionCardResult==CashNGunsSystem.UNSUCCESSFUL){
            System.out.println("WARNING: Invalid card in hand");
            System.out.println("");
          }
          else if (actionCardResult==CashNGunsSystem.INVALID_CARD_ID){
            System.out.println("WARNING: Invalid card ID");
          }
          else if (actionCardResult==CashNGunsSystem.LOST_PLAYER){
            System.out.println("Player "+target+" has lost, change a new target");
          }
          else if (actionCardResult==CashNGunsSystem.INVALID_TARGET_ID){
            System.out.println("WARNING: Invalid Target ID");
          }
          else if(actionCardResult==CashNGunsSystem.INVALID_PLAYER_ID){
            System.out.println("WARNING: Invalid Player ID");
          }
          else if(actionCardResult==-10){
            System.out.println("WARNING: You are aiming at yourself");
          }
        } 
        result2=false;
      }
      
      //print out the target list
      dp.ShowTarget(gs);
      System.out.println("");
      
      //godfather card
      //loop if invalid option
      while(true){
        System.out.println("Godfather in this round is Player#"+gs.GetGodfatherId());
        System.out.println("Choose the Player you want to change aim:");
        System.out.print("Shooter ID: ");
        int shooterId=input.nextInt();
        System.out.print("Target ID");
        int target=input.nextInt();
        int changeTargetResult= gs.ChangeTarget(shooterId, target);
        
        if(changeTargetResult==CashNGunsSystem.SUCCESSFUL){
          System.out.println("New Target successfully changed");
          System.out.println("Player #"+shooterId+ " is currently aiming at Player #"+target);
          break;
        }
        else if (changeTargetResult==CashNGunsSystem.INVALID_TARGET_ID){
          System.out.println("WARNING: Invalid Target ID");
          System.out.println("");
        }
        else if (changeTargetResult==-10){
          System.out.println("WARNING: Shooter Id and Target Id are the same");
          System.out.println("");
        }
        else if (changeTargetResult==CashNGunsSystem.LOST_PLAYER){
          System.out.println("WARNING: Targetted player has lost"); 
          System.out.println("");
        }
        else{
          System.out.println("WARNING: Invalid Shooter ID");
          System.out.println("");
        } 
      }
      
      input.nextLine();
      //loop for other player for surrender
      while(true){
        //loop if option is invalid
        while(true){ 
          System.out.println("");
          System.out.println("Player #"+gs.GetCurrPlayerId()+"'s turn");
          System.out.println("=========================");
          System.out.print("Surrender (Y/N)");
          String option2=input.nextLine().toUpperCase();
          int char2=option2.charAt(0);
          int surrResult=gs.Surrender(char2);
          
          if(surrResult==CashNGunsSystem.SUCCESSFUL){
            break;
          }
          else{
            System.out.println("WARNING: Invalid Option");
          }
        }
        
        //after exiting invalid input, switch player
        if (gs.GetCurrPlayerId()==numPlayers){
          gs.SwitchPlayer();//switch player
          break;
        }
        else{
          gs.SwitchPlayer(); //switch player
        }
      }
      
      //print out list of players that are shot 
      System.out.println("");
      System.out.println("======================================================");
      System.out.println("List of Players that are shot in Round #"+numRound);
      System.out.println("======================================================");
      int[] shotList=gs.GetFinalShotList();
      if(shotList.length==0){
        System.out.println("Nobody was shot");
      }
      else{
        for(int i=0; i<shotList.length; i++) {
          System.out.println((i + 1) + ". Player #" + shotList[i]);
        }
      }
      
      System.out.println("");
      System.out.println("Round #"+gs.GetNumRound());
      System.out.println("==================================");
      System.out.println("              LOOTS");
      System.out.println("==================================");
      gs.GetTableDeckName();
      //loop until all cards are drawn
      boolean isCardsLeft = true ;
      int counterLoots=0;
      while(isCardsLeft){
        if(gs.IsAllPlayersLostCurrentRound()==true){
          isCardsLeft=false;
        }
        else{
          if(counterLoots  >= 8){
            isCardsLeft = false ;
            counterLoots=0;
          }
          else{
            //loop for all players ID that wins in the current round to draw card
            for(int i=1;i<=gs.GetNumPlayers();i++){
              //if win
              if(gs.IsShot(i)==false && gs.HasSurrendered(i)==false && gs.CheckPlayersStatus(i)==CashNGunsSystem.ACTIVE_PLAYER){
                gs.SetCurrPlayer(i);
                boolean result4=true;
                
                //loop if option is invalid
                while(result4){
                  System.out.print("Player #"+i+" pick a card:");
                  int pick=input.nextInt();
                  int pickResult= gs.DrawCards(pick); 
                  
                  if(pickResult==CashNGunsSystem.SUCCESSFUL){
                    counterLoots++;
                    result4=false;
                    
                  }
                  else if (pickResult==CashNGunsSystem.USED_CARD){
                    System.out.println("WARNING: Card was taken");
                    System.out.println("");
                  }
                  else{
                    System.out.println("WARNING: Invalid Card Id");
                    System.out.println("");
                  }
                }
                System.out.println("");
              }
              if(counterLoots==8){
                break;
              }
            } 
          }
        }
      }
      
      //check number of round
      //things to change before going next round
      if(numRound!=2){
        gs.ResetTargetList();
        numRound++;
        gs.SetNumRound(numRound);
      }
      //break from loop if it is the eighth round
      else if(numRound==2){
        System.out.println("=======================================================");
        System.out.println("                        GAME ENDS");
        System.out.println("=======================================================");
        int maxDiamondsPlayer=gs.MaxDiamondsPlayer();
        if(maxDiamondsPlayer!=CashNGunsSystem.UNSUCCESSFUL){
          System.out.println("Player #"+gs.MaxDiamondsPlayer()+" has the most diamonds, "+gs.MaxDiamondsPlayer()+" earned extra $100k Cash");
        }
        System.out.println("");
        int winnerId=gs.GetWinnerId();
        if(winnerId!=CashNGunsSystem.UNSUCCESSFUL){
          System.out.println("Congratulations Player"+gs.GetWinnerId() +" has won the game");
        }
        dp.GameHeader();
        result3=false;
      }
    }
  }
}