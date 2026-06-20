package util;
import java.util.Scanner;
import model.Position;

/**
 *
 * @author SUBIN
 */
public class Inputter {
    private static final Scanner sc = new Scanner(System.in);
    
    public static String inputString (String mess){
        System.out.print(mess);
        return sc.nextLine().trim();
    }
    
    public static int inputInteger (String mess){
        while (true){
            try{
                System.out.print(mess);
                return Integer.parseInt(sc.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.println("Invalid value!");
            }
        }
    }
    
    public static double inputDouble(String mess){
        while(true){
           try{
               System.out.print(mess);
               return Double.parseDouble(sc.nextLine());
           }catch(NumberFormatException e){
               System.out.println("Invalid Value!");
           }
        }
    }
    public static String inputPattern(String mess, String regex, String error){
        while(true){
            String input = inputString(mess);
            if(input.matches(regex)){
                return input;
            }else {
                System.out.println(error);
            }
        }
    }
    
    public static String inputNameAndSponsor(String mess, String error){
        while(true){
            String input = inputString(mess);
            if(Validator.validString(input)){
                return input;
            }else {
                System.out.println(error);
            }
        }
    }
    public static int inputShirtNumber(String mess, String error){
        while(true){
            int num = inputInteger(mess);
            if(Validator.validShirtNumber(num)){
                return num;
            }else{
                System.out.println(error);
            }
        }
    }
    
    public static Position inputPosition(String mess) {
        while (true) {
            String input = inputString(mess);
            Position position = Position.parsePosition(input);
            if (position != null) {
                return position;
            }
            System.out.println("Invalid Value!");
        }
    }
    
    public static Position inputPositionForUpdate (String mess){
        while(true){
            String input = Inputter.inputString(mess);
            //enter --> skip updating
            if(input.trim().isEmpty())
                return null;
            
            Position position = Position.parsePosition(input);
            if(position != null) return position; 
                System.out.println("Invalid Value!");
        }
        
    }
}
