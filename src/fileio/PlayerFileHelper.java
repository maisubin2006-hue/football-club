package fileio;
import model.Player;
import model.Position;
import java.util.List;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;


/**
 *
 * @author SUBIN
 */
public class PlayerFileHelper implements IFileReadWrite<Player> {
    private final String FILE_NAME = "players.txt";
    
    @Override 
    public void saveToFile (List <Player> list){
        try{
            BufferedWriter bw = new BufferedWriter (new FileWriter (FILE_NAME));
            
            for (Player p : list){
                bw.write(p.toDataString());
                bw.newLine();
            }
            bw.close();
        }catch (IOException e){
            System.out.println ("Error Saving File!");
        }
    }
    
    @Override
    public List<Player> loadFromFile (){
        List<Player> list = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader (new FileReader(FILE_NAME));
            String line;
            
            while ((line = br.readLine()) != null){
                String[] part = line.split(",");
                
                Position position = Position.parsePosition(part[3].trim());
                int shirtNumber = Integer.parseInt(part[4].trim());
                
                Player p = new Player(
                                        part[0].trim(),
                                        part[1].trim(),
                                        part[2].trim(),
                                        position,
                                        shirtNumber);
                list.add(p);
            }
            br.close();
            
        }catch(IOException e){
            System.out.println("Error Loading File!");
        }
        
        
        return list;
    }
    
}
