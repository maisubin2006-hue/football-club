package fileio;
import model.Club;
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
public class ClubFileHelper implements IFileReadWrite<Club>   {
    //bien duong dan file
    private static final String FILE_NAME = "clubs.txt";
    
    @Override 
    public void saveToFile (List<Club> list){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter (FILE_NAME));
            for (Club c : list){
                bw.write(c.toDataString());
                bw.newLine();
            }
            bw.close();
        }catch(IOException e){
            System.out.println("Error Saving File!");
        }
    }
    @Override
    public List<Club> loadFromFile(){
        List<Club> list = new ArrayList<>();
        try{
            BufferedReader br = new BufferedReader (new FileReader(FILE_NAME)); 
            String line;
            while ((line = br.readLine()) != null){
                String[] part = line.split(",");
                
                Club c = new Club(
                                    part[0].trim(),
                                    part[1].trim(),
                                    part[2].trim(),
                                    Double.parseDouble(part[3].trim()));
                list.add(c);
            }
            br.close();
        }catch (IOException e){
            System.out.println ("Error Loading FIle");
        }
        
        
        return list;
    }
}
