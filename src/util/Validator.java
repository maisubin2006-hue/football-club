package util;

/**
 *
 * @author SUBIN
 */
public class Validator {
    public static final String ID_CLUB_PATTERN = "^CL-\\d{4}$";
    public static final String ID_PLAYER_PATTERN = "^P\\d{4}$";
    
    
    public static boolean validString (String name){
        return name != null && !name.isEmpty();
    }

    public static boolean validShirtNumber(int num){
        return num >= 1 && num <= 99;
    }
    public static boolean hasContent (String str){
        return str != null && !str.trim().isEmpty();
    }
}
