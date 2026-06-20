package main;
import controller.ClubController;
import controller.PlayerController;
import fileio.ClubFileHelper;
import fileio.PlayerFileHelper;
import manager.ClubManager;
import manager.PlayerManager;
import view.View;
import util.Inputter;

/**
 *
 * @author SUBIN
 */
public class Main {

    public static void main (String args []) throws Exception{
        ClubManager clubManager = new ClubManager();
        PlayerManager playerManager = new PlayerManager();
        View view = new View();
        ClubController clubController = new ClubController(clubManager, view);
        PlayerController playerController = new PlayerController (playerManager, view, clubManager);
        ClubFileHelper clubFileHelper = new ClubFileHelper ();
        PlayerFileHelper playerFileHelper = new PlayerFileHelper();
        
        while (true) {
            view.showMenu();
            
            int choice = Inputter.inputInteger("Chose: ");
            switch (choice){
                case 1:
                    clubController.showALlClubs();
                    break;
                case 2: 
                    clubController.addNewClub();
                    break;
                case 3: 
                    clubController.findClubById();
                    break;
                case 4: 
                    clubController.updateInfoClub();
                    break;
                case 5: 
                    clubController.filterBudget();
                    break;
                case 6: 
                    playerController.sortedPlayerList();
                    break;
                case 7: 
                    playerController.findPlayerByName();
                    break;
                case 8: 
                    playerController.addPLayer();
                    break;
                case 9: 
                    playerController.removePlayer();
                    break;
                case 10: 
                    playerController.updatePlayer();
                    break;
                case 11: 
                    playerController.findPlayerByPosition();
                    break;
                case 12: 
                    clubFileHelper.saveToFile(clubManager.getAll());
                    playerFileHelper.saveToFile(playerManager.getAll());
                    System.out.println("Save Successfully");
                    break;
                case 13: 
                    clubManager.clear();
                    playerManager.clear();
                    clubManager.addAll(clubFileHelper.loadFromFile());
                    playerManager.addAll(playerFileHelper.loadFromFile());  
                    break;
                case 14: 
                    System.out.println ("Exit");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        
        
        
        
    }
}
