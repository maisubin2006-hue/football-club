package model;

/**
 *
 * @author SUBIN
 */
public enum Position {
    //Goalkeeper, Defender, Midfielder, Forward, Winger 
    // Name    |Display Name|
    GOALKEEPER("Goalkeeper"),
    DEFENDER("Defender"),
    MIDFIELDER("Midfielder"),
    FORWARD("Forward"),
    WINGER("Winger");
    private final String displayName;

    private Position(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Position parsePosition(String text) {
        for (Position p : Position.values()) {
            if (p.getDisplayName().equalsIgnoreCase(text) || p.name().equalsIgnoreCase(text)) {
                return p;
            }
        }
        return null;
    }
}
