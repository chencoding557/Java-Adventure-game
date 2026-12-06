
/**
 * This class defines various items which the player can interact with.
 * The properties of each item include its name, weight and portability
 *(i.e. whether the player can carry them or not).
 *
 * @author Yichen Zhao
 * @version PPA Assignment 1: 30/11/2026
 */

public class Item
{
    private String name;
    private int weight;
    private boolean portable;
    private String effect;

    /**
     * Create items and initialise properties.
     */
    public Item(String name, int weight, boolean portable, String effect)
    {
        this.name = name;
        this.weight = weight;
        this.portable = portable;
        this.effect = effect;
    }

    /**
     * Get name of item.
     */
    public String getName()
    {
        return name;
    }
    
    /**
     * Get weight of item.
     */
    public int getWeight()
    {
        return weight;
    }
    
    /**
     * Get portability of item.
     */
    public boolean isPortable()
    {
        return portable;
    }
    
    /**
     * Uses item on a target.
     */
    public void use(Game game, String target)
    {
        System.out.println("Nothing happens.");
    }
}