package controller;
import manager.ClubManager;
import view.View;
import util.Inputter;
import util.Validator;
import model.Club;
import java.util.List;

/**
 *
 * @author SUBIN
 */
public class ClubController {
    private ClubManager clubManager;
    private View view;

    public ClubController(ClubManager clubManager, View view) {
        this.clubManager = clubManager;
        this.view = view;
    }

    
    
    // show all clubs
    public void showALlClubs (){
        view.showAllClubs(clubManager.getAll());
    }
    
    //add new club
    public void addNewClub(){
        String id;
        while(true){
            id = Inputter.inputPattern("Enter CLub ID(CL-xxxx): ", Validator.ID_CLUB_PATTERN, "Invalid Value!");
            if(!clubManager.isDuplicateClubId(id)){
                break;
            }
            System.out.println("This Club ID Already Exits!");
        }
        
        String name = Inputter.inputNameAndSponsor("Enter Club Name: ", "Can Not Be Empty");
        String sponsor = Inputter.inputNameAndSponsor("Enter Sponsor: ", "Can Not Be Sponsor");
        double budget = Inputter.inputDouble("Enter Budget: ");
        
        Club club = new Club(id, name, sponsor, budget);
        clubManager.addClub(club);
    }
    
    public void findClubById(){
        String id = Inputter.inputPattern("Search Club (Input ID): ", Validator.ID_CLUB_PATTERN, "Invalid value!");
        Club club = clubManager.findClubById(id);
        view.showClub(club);
    }
    
    public void updateInfoClub(){
        String id = Inputter.inputPattern("Update Club Information (Input ID): :  ", Validator.ID_CLUB_PATTERN, "Invalidvalue");
        Club oldInfo = clubManager.findClubById(id);
        view.showClub(oldInfo);
        
        String newName = Inputter.inputString("Enter New Name: ");
        String newSponsor = Inputter.inputString("Enter New Sponsor: ");
        String inputBudget = Inputter.inputString("Enter New Budget: ");
        double newBudget = 0;
        
        if(!inputBudget.isEmpty()){
            newBudget = Double.parseDouble(inputBudget);
        }
        
        Club newInfo = new Club();
        
        newInfo.setClubName(newName);
        newInfo.setSponsorBrand(newSponsor);
        newInfo.setBudget(newBudget);
        
        clubManager.clubUpdating(id, newInfo);
        view.showClub(oldInfo);
        System.out.println("Update Successfully");
    }
    
    public void filterBudget(){
        double maxBudget = Inputter.inputDouble("Enter Maxium Budget: ");
        List<Club> result = clubManager.filterByBudget(maxBudget);
        view.showAllClubs(result);
    }
}
