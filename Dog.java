
/**
 * Class initialising Rufus the dog.
 * Rufus spawns in cafeteria, and stays there until player feeds it a biscuit.
 * From there, it follows the player.
 * 
 * @author Yichen Zhao
 * @version 2026 version 3.0
 */
public class Dog
{
    private boolean following;

    /**
     * Constructor for objects of class Dog
     */
    public Dog()
    {
        following = false;
    }
    
    /**
     * Feed Rufus
     */
    public void feed()
    {
        following = true;
        System.out.println("Rufus eats the biscuit and wags its tail.");
        System.out.println("Rufus is now following you.");
    }
    
    /**
     * Returns true if Rufus is following player
     */
    public boolean isFollowing()
    {
        return following;
    }
}
