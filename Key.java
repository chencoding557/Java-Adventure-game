
/**
 * This class defines item key and its uses.
 * @author Yichen Zhao
 * @version PPA Assignment 1: 30/11/2026
 */
public class Key extends Item
{
    // instance variables - replace the example below with your own

    /**
     * Constructor for objects of class Key
     */
    public Key()
    {
        super("key", 1, true, "Hint: Where would we use this key?");
    }

    /**
     *
     * @Override
     */
    public void use(Game game, String target)
    {
        if(target.equalsIgnoreCase("padlock"))
        {
            System.out.println("The key has unlocked the padlock.");
            game.unlockDoors();
        }
        else
        {
            System.out.println("Cannot use the key on that."); 
        }
    }
}