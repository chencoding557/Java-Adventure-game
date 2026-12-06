/**
 * This class defines the item HazmatSuit and its uses.
 * @author Yichen Zhao
 * @version PPA Assignment 1: 30/11/2026
 */

public class HazmatSuit extends Item
{
    /**
     * Constructor for objects of class HazmatSuit
     */
    public HazmatSuit()
    {
        super("hazmatsuit", 10, true, "Protects against radiation. \n Comfortable outdoor wear!");
    }
    
    /**
     * @Override
     */
    public void use(Game game, String target)
    {
        // Prevent player from repeatedly equipping hazmat suit
        if (game.isHazmatSuitEquipped())
        {
            System.out.println("You are already wearing the hazmat suit.");
            return;
        }
        game.setHazmatSuitEquipped(true);
        System.out.println("You have equipped the hazmat suit, weight 10");
    }
    
}