package manager;
import java.util.ArrayList;
import java.util.List;
import model.Club;
import util.Validator;
/**
 *
 * @author SUBIN
 */
public class ClubManager {
    private final List<Club> clubList;
    
    public ClubManager(){
        clubList = new ArrayList<>();
    }
    
//    Show All List
    public List<Club> getAll(){
        return clubList;
    }
//    can cho loadFile (clear ram)
    public void clear(){
        clubList.clear();
    }
    public void addAll (List<Club> list){
        clubList.addAll(list);
    }
    
//    Add new Club
    public void addClub(Club club){
        clubList.add(club);
    }
    
//    Search by ID
    
    public Club findClubById(String id){
        for (Club c : clubList){
            if(c.getClubId().equalsIgnoreCase(id)) return c;
        }
        return null;
    }
    public boolean isDuplicateClubId(String id){
        return findClubById(id) != null;//neu khac null --> bi trung --> return true
    }
//    Upadate
    public boolean clubUpdating (String id, Club newInfo){
        Club oldClub = findClubById (id);
        if(oldClub == null) return false;
        
        // update name club
        if(Validator.hasContent(newInfo.getClubName())){
            oldClub.setClubName(newInfo.getClubName());
        }
        //update Sponsor Brand
        if(Validator.hasContent(newInfo.getSponsorBrand())){
            oldClub.setSponsorBrand(newInfo.getSponsorBrand());
        }
        // update Budget
        if(newInfo.getBudget() > 0){
            oldClub.setBudget(newInfo.getBudget());
        }
        return true;
    }
    
//    fill 
    public List<Club> filterByBudget(double maxBudget){
        List<Club> result = new ArrayList<>();
        for(Club c : clubList){
            if(c.getBudget() <= maxBudget){
                result.add(c);
            }
        }
        return result;
    }
    
}
