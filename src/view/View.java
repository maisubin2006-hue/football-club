package view;
import model.Club;
import model.Player;
import model.Position;
import java.util.List;

/**
 *
 * @author SUBIN
 */
public class View {
    public void showMenu(){
        
        System.out.println("================= Menu =================");
        
        String [] options = {
            "List of all clubs",
            "Add a new club",
            "Search for a club by ID",
            "Update a club by ID",
            "List of all clubs with budget ≤ input value",
            "List all players in ascending order of club names",
            "Search players by partial player name",
            "Add a new player",
            "Remove a player with ID",
            "Update a player with an ID",
            "List all players by a specific position",
            "Save data to files",
            "Load data from files",
            "Quit program",
        };
        
        for(int i = 0; i < options.length; i ++){
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.println("========================================");
    }
    // sjpw one club
    public void showClub (Club club){
        if(club == null){
            System.out.println ("Club Is Not Found");
            return;
        }
        System.out.println (club);
    }
    
    // show all club 
    public void showAllClubs (List<Club> list){
        if(list.isEmpty()){
            System.out.println("No Club Found");
            return;
        }
        
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-10s | %-20s | %-15s | %-15s\n", "ID", "NAME", "SPONSOR", "BUDGET");
        System.out.println("--------------------------------------------------------------");
        
        for(Club c : list){
            System.out.println(c);
        }
    }
    
    public void showPositionList(){
        System.out.println("===== POSITION LIST =====");
        for(Position p : Position.values()){
            System.out.println("- " + p.getDisplayName());
        } 
    }
    
    //Show Player
    public void showPlayer (Player p){
        if (p == null){
            System.out.println("Player Is Not Found");
            return;
        }
        System.out.println(p);
    }
    // show All Players 
    public void showAllPlayers (List<Player> list){
        if(list.isEmpty()){
            System.out.println("No Player Found");
            return;
        }
        
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-10s | %-10s | %-20s | %-15s | %-5s\n", "PLAYER ID", "CLUB ID", "PLAYER NAME", "POSITION", "SHIRT NUMBER");
        System.out.println("--------------------------------------------------------------");
        
        for (Player p : list){
            System.out.println(p);
        }
    }
}
