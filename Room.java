import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Class Room - a room in an adventure game.
 *
 * This class is part of the "World of Zuul" application. 
 * "World of Zuul" is a very simple, text based adventure game.  
 *
 * A "Room" represents one location in the scenery of the game.  It is 
 * connected to other rooms via exits.  For each existing exit, the room 
 * stores a reference to the neighboring room.
 * 
 * @author  Yichen Zhao, Michael Kölling and David J. Barnes
 * @version 2026 version 3.0
 */

public class Room
{
    private String description;
    private HashMap<String, Room> exits;            // stores exits without locks in this room.
    private HashMap<String, Boolean> lockedExits;  // Stores exits with locks in this room.
    private boolean locked;
    private ArrayList<Item> items;                // stores items found in this room.
    /**
     * Create a room described "description". Initially, it has
     * no exits. "description" is something like "the cafeteria" or
     * "the control room".
     * @param description The room's description.
     */
    public Room(String description) 
    {
        this.description = description;
        exits = new HashMap<>();
        lockedExits = new HashMap<>();
        items = new ArrayList<Item>();
    }

    /**
     * Define an exit from this room.
     * @param direction The direction of the exit.
     * @param neighbor  The room to which the exit leads.
     */
    public void setExit(String direction, Room neighbor) 
    {
        exits.put(direction, neighbor);
    }

    /**
     * Define locked exits which must be opened using Item key
     */
    public void setLockedExit(String direction, Room neighbour)
    {
        exits.put(direction, neighbour);
        lockedExits.put(direction, true);
    }
    
    /**
     * Check whether exit is locked 
     */
    public boolean isExitLocked(String direction)
    {
        if (!lockedExits.containsKey(direction))
        {
            return false;
        }
        return lockedExits.get(direction);
    }
    
    /**
     * @return The short description of the room
     * (the one that was defined in the constructor).
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * Return a description of the room in the form:
     *     You are in the Decontamination Chamber.
     *     Exits: west
     * @return A long description of this room
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString() + ".\n" + getItemString();
    }

    /**
     * Return a string describing the room's exits, for example
     * "Exits: north west".
     * @return Details of the room's exits.
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * Return the room that is reached if we go from this room in direction
     * "direction". If there is no room in that direction, return null.
     * @param direction The exit's direction.
     * @return The room in the given direction.
     */
    public Room getExit(String direction) 
    {
        return exits.get(direction);
    }
    
    /**
     * Add item to room.
     */
    public void addItem(Item item)
    {
        items.add(item);
    }
    
    /**
     * Remove item from room.
     */
    public void removeItem(Item item)
    {
        items.remove(item);
    }
    
    /**
     * Search for item in room by name.
     */
    public Item findItem(String name)
    {
        for(Item item : items)
        {
            if (item.getName().equalsIgnoreCase(name))      // ignore upper/lower casing of entered item name
            {
                return item;
            }
        }
        return null;
    }
    
    
    
    /**
     * Display all items that are present in room, followed by their weight
     */
    private String getItemString()
    {
        if (items.isEmpty())
        {
            return "No items here";
        }
        
        String returnString = "Items: ";
        
        for (Item item : items)
        {
            returnString += item.getName() + "(" + item.getWeight()+ ") ";
        }
        return returnString;
    }
}

