package controller;
import model.Player;
import model.Position;
import manager.PlayerManager;
import manager.ClubManager;
import view.View;
import java.util.List;
import util.Inputter;
import util.Validator;

/**
 *
 * @author SUBIN
 */
public class PlayerController {
    private PlayerManager playerManager;
    private ClubManager clubManager;
    private View view;

    public PlayerController(PlayerManager playerManager, View view, ClubManager clubManager) {
        this.playerManager = playerManager;
        this.view = view;
        this.clubManager = clubManager;
    }
    
    public void sortedPlayerList(){
        List<Player>result = playerManager.getSortedPlayer(clubManager);
        view.showAllPlayers(result);
    }
    
    public void findPlayerByName (){
        String keyword = Inputter.inputNameAndSponsor("Search Player (Enter Name): ", "Can Not Be Empty!");
        List<Player> result = playerManager.findPlayerByName(keyword);
        
        view.showAllPlayers(result);
    }
    
    public void addPLayer (){
        String id; 
        
        while (true){
            id = Inputter.inputPattern("Enter Player ID((Pxxxx)): ", Validator.ID_PLAYER_PATTERN, "Invalid Value!");
            if(!playerManager.isDuplicatePlayerId(id)){
                break;
            }
            System.out.println("This Player ID Already Exists!");
        }
        
        view.showAllClubs(clubManager.getAll());
        String clubId;
        while(true){
            clubId = Inputter.inputPattern("Enter Club Id for PLayer(CL-xxxx): ", Validator.ID_CLUB_PATTERN, "Invalid Value!");
            if(clubManager.isDuplicateClubId(clubId)){
                break;
            }
            System.out.println("This Club Is Not Exits");
        }
        
        String name = Inputter.inputNameAndSponsor("Enter Player Name(Pxxxx): ", "Can Not Be Empty");
        
        view.showPositionList();
        Position position = Inputter.inputPosition("Enter Position: ");
        
        int shirtNumber;
        while(true){
            shirtNumber = Inputter.inputShirtNumber("Input Shirt Number (1-99): ", "Invalid value");
            if(!playerManager.isShirtNumberExisted(clubId, shirtNumber)){
                break;
            }
            System.out.println("This Shirt Number Already Exists In This Club!"); 
        }
       
        Player player = new Player (id, clubId, name, position,shirtNumber);
        playerManager.addPlayer(player);
    }
    
    public void removePlayer (){
        String id = Inputter.inputPattern("Remove PLayer (Input PLayer ID): ", Validator.ID_PLAYER_PATTERN, "Invalid value");
        Player player = playerManager.findPlayerById(id);
        
        if(player == null){
            System.out.println("This Player Does Not Exits!");
            return;
        }
        view.showPlayer(player);
        
        String confirm = Inputter.inputString("Are You Sure (Y/S): ");
        
        if(confirm.equalsIgnoreCase("Y")){
            playerManager.removePlayerById(id);
            System.out.println("Remove Successfully");
        }
    }
    
    public void updatePlayer(){
        String id = Inputter.inputPattern("Update Player(Input PLater ID: )", Validator.ID_PLAYER_PATTERN, "Invalid value");
        Player oldInfo = playerManager.findPlayerById(id);
        
        if(oldInfo == null){
            System.out.println("THis Player Is Not Exist!");
            return;
        }
        view.showPlayer(oldInfo);
        
        String newName = Inputter.inputNameAndSponsor("Enter New Name: ", "Can Not Be Empty!");
        
        view.showPositionList();
        Position newPosition = Inputter.inputPositionForUpdate("Enter New Position: ");
        
        String inputShirtNumber = Inputter.inputString("Enter Shirt Number(1-99): ");
        int newShirtNumber = 0;
        if(!inputShirtNumber.trim().isEmpty()){
            newShirtNumber = Integer.parseInt(inputShirtNumber);
            if(!Validator.validShirtNumber(newShirtNumber)){
                System.out.println("Invalid Value!");
                return;
            }
            if(playerManager.isShirtNumberExistedForUpdate(id, oldInfo.getClubId(), newShirtNumber)){
                System.out.println("This Shirt Number Already Exist In This Club!");
                return;
            }
        }
        
        Player newInfo = new Player();
        newInfo.setPlayerName(newName);
        newInfo.setPosition(newPosition);
        newInfo.setShirtNumber(newShirtNumber);
        
        if(playerManager.playerUpdate(id, newInfo)){
            System.out.println("Update Successfully");
        } 
    }
    
    public void findPlayerByPosition (){
        view.showPositionList();
        Position position = Inputter.inputPosition("Search Player (Input Position): ");
        
        List <Player> result = playerManager.findByPosition(position);
        view.showAllPlayers(result);
    }
}
