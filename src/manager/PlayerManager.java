package manager;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import model.Player;
import model.Club;
import model.Position;
import util.Validator;
/**
 *
 * @author SUBIN
 */
public class PlayerManager {
    private final List<Player> playerList;
    
    public PlayerManager(){
        playerList = new ArrayList<>();
    }
    
//    List ALl Player
    public List<Player> getAll(){
        return playerList;
    }
//    can cho loadFile (clear ram)
    public void clear (){
        playerList.clear();
    }
    public void addAll (List<Player> list){
        playerList.addAll(list);
    }
//    add club
    public void addClub(Player player){
        playerList.add(player);
    }
//    Find Player BY ID
    public Player findPlayerById(String id){
        for(Player p : playerList){
            if(p.getPlayerId().equalsIgnoreCase(id)){
                return p;
            }
        }
        return null;
    }
//    isDuplicate
    public boolean isDuplicatePlayerId(String id){
        return findPlayerById(id) != null;
    }
    
//   Search By Name
    public List<Player> findPlayerByName(String keyWord){
        List<Player> result = new ArrayList<>();
        for(Player p : playerList){
            if(p.getPlayerName().toLowerCase().contains(keyWord.toLowerCase())) 
                result.add(p);
        }
        return result;
    }
    
//    Remove By Id
    public boolean removePlayerById(String id){
        Player p = findPlayerById(id);
        if(p != null){
            playerList.remove(p);
            return true;
        }
        return false;
    }
    
//    Add Player
    public void addPlayer(Player player){
        playerList.add(player);
    }
    
//    Uppdate player
    public boolean playerUpdate(String id, Player newInfo){
        Player oldInfo = findPlayerById(id);
        
        if(oldInfo == null){
            return false;
        }
        // update name
        if(Validator.hasContent(newInfo.getPlayerName())){  
            oldInfo.setPlayerName(newInfo.getPlayerName());
        }
        // position
        if(newInfo.getPosition() != null){
            oldInfo.setPosition(newInfo.getPosition());
        }
        // number shirt
        if(newInfo.getShirtNumber() > 0){
            oldInfo.setShirtNumber(newInfo.getShirtNumber());
        }
        return true;
    }
    
    public boolean isShirtNumberExisted (String clubId, int shirtNumber){
        for(Player p : playerList){
            if(p.getClubId().equalsIgnoreCase(clubId) && p.getShirtNumber() == shirtNumber) return true;
        }
        return false;
    }
    
    public boolean isShirtNumberExistedForUpdate (String playerId, String clubId, int shirtNumber){
        for(Player p : playerList){
            if(!p.getPlayerId().equalsIgnoreCase(playerId)&&
                    p.getClubId().equalsIgnoreCase(playerId)&& 
                        p.getShirtNumber() == shirtNumber)
                return true;
        }
        return false;
    }
    
    public List<Player> findByPosition (Position position){
        List<Player> result = new ArrayList<>();
        for(Player p : playerList){
            if (p.getPosition() == position) result.add(p);
        }
        return result;
    }
    
    public List<Player> getSortedPlayer (ClubManager clubManager){
        List<Player> result = new ArrayList<>(playerList); // create a copy playerList
        Collections.sort (result, new Comparator<Player>(){
           @Override
           public int compare (Player p1, Player p2){
               
               Club c1 = clubManager.findClubById(p1.getClubId());
               Club c2 = clubManager.findClubById(p2.getClubId());
               
               String clubName1 = c1.getClubName();
               String clubName2 = c2.getClubName();
               
               int compareClub = clubName1.compareToIgnoreCase(clubName2); // so sanh tang dan
               
               if (compareClub != 0){
                   return compareClub;
               }
               
               return Integer.compare(p1.getShirtNumber(), p2.getShirtNumber());
           }
           
        });
        return result;
    }
    
}
