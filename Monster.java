/**
 * Class initialising 'it' the monster.
 * 'it' spawns in cafeteria, and stays there until player unlocks all doors using padlock.
 * From there, it traverses a sequence of rooms, reaching the tunnel eventually.
 * If it encounters the player in the same room at any point, it is teleported to the tunnel.

 * @author Yichen Zhao
 * @version PPA Assignment 1: 30/11/2026
 */
public class Monster
{
    private int stage;          //the monster 'it' moves in stages
    
    /**
     * Constructor for objects of class Monster
     */
    public Monster()
    {
        stage = 0;
    }
    
    /**
     * Move one step along path
     */
    public void move()
    {
        stage++;
    }
    
    /**
     * Track current stage of movement
     */
    public int getStage()
    {
        return stage;
    }
    
    /**
     * If player encounters monster with rufus at their side, monster retreats directly to tunnel.
     */
    public void retreatToTunnel()
    {
        stage = 8;
    }
}