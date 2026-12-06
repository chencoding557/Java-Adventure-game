import java.util.ArrayList;
import java.util.Stack;
import java.util.Random;
/**
 *  This class is the main class of the "Nuclear Aftermath" application. 
 *  "Nuclear Aftermath" is a very simple, text based adventure game.  Users 
 *  can walk around some scenery. That's all. It should really be extended 
 *  to make it more interesting!
 * 
 *  To play this game, create an instance of this class and call the "play"
 *  method.
 * 
 *  This main class creates and initialises all the others: it creates all
 *  rooms, items, creates the parser and starts the game.  It also evaluates and
 *  executes the commands that the parser returns.
 * 
 * @author  Yichen Zhao, Michael Kölling and David J. Barnes
 * @version 2026 version 3.0
 */

public class Game 
{
    private Parser parser;
    private Random random;
    
    // Initialise rooms as fields, so they can be used in the entire class
    private Room decontaminationChamber;
    private Room tunnel;
    private Room elevatorLvB1;
    private Room cafeteria;
    private Room armory;
    private Room storage;
    private Room lobby;
    private Room elevatorLvB2;
    private Room elevatorLvB3;
    private Room controlRoom;
    private Room roomDanger;
    
    private Room currentRoom;                   // The room that the player is currently in
    private Room outside;                       // Outside: win condition
    private Stack<Room> roomHistory;            // Stack for history of visited rooms in order
    
    private boolean doorsUnlocked;              // Condition: whether locked doors are unlocked
    private boolean hazmatSuitEquipped;         // Checks whether the item 'hazmatsuit' has been equipped
    
    private Dog rufus;                          // Define character: rufus the dog (friendly)
    private Monster it;                         // Define character: 'it' the monster (hostile)
    private boolean monsterRetreated;           // Condition: triggered if monster meets player with rufus
    
    private boolean gameOver;                   // State: the game has finished, either resulting in a win or loss
    
    // Define inventory as arraylist of Item instances
    private ArrayList<Item> inventory;
    
    // Set maximum weight portable by player character to be 15
    private final int MAX_WEIGHT = 10;
    /**
     * Create the game and initialise its internal map, characters, states and player inventory.
     */
    public Game() 
    {
        createRooms();
        parser = new Parser();
        random = new Random();
        
        // Initialise history of rooms visited as a stack, for LIFO
        roomHistory = new Stack<Room>();
        
        // Initialise all locked doors to remain locked
        doorsUnlocked = false;
        
        // Initialise player to not have hazmat suit equipped
        hazmatSuitEquipped = false;
        
        // Initialise character rufus
        rufus = new Dog();
        
        // Initialise character 'it'
        it = new Monster();
        
        // Initialise monster state to have not retreated
        monsterRetreated = false;
        
        // Create and initialise player inventory to be empty
        inventory = new ArrayList<>();
        
        // Initialise: game is not over until end condition reached
        gameOver = false;
    }

    /**
     * Create all the rooms and link their exits together.
     * Initialise rooms to be locked or unlocked.
     * Create objects and initialise them to spawn in rooms.
     */
    private void createRooms()
    {
        // create the rooms
        decontaminationChamber = new Room("in the Decontamination Chamber");
        tunnel = new Room("in the Tunnel");
        elevatorLvB1 = new Room("in the Elevator Level B1");
        cafeteria = new Room("in the Cafeteria");
        armory = new Room("in the Armory");
        storage = new Room("in the Storage unit");
        lobby = new Room("in the Lobby");
        elevatorLvB2 = new Room("in the Elevator Level B2");
        elevatorLvB3 = new Room("in the Elevator Level B3");
        controlRoom = new Room("in the Control Room");
        roomDanger = new Room("in Room!?");
        outside = new Room("outside");
        
        // initialise room exits
        // The following rooms are locked (thus exits going from other rooms to them are locked):
        // Decontamination chamber, Elevator Level B1, Elevator Level B2, Elevator Level B3, Armory, Room???

        // Exit from decontaminationChamber:
        decontaminationChamber.setExit("west", tunnel);
        decontaminationChamber.setExit("east", outside);
        
        // Exits from tunnel:
        tunnel.setLockedExit("east", decontaminationChamber);
        tunnel.setExit("south-west", elevatorLvB1);
        
        // Exits from elevatorLvB1:
        elevatorLvB1.setExit("north-east", tunnel);
        elevatorLvB1.setExit("east", cafeteria);
        elevatorLvB1.setLockedExit("south", elevatorLvB2);
        
        // Exits from cafeteria:
        cafeteria.setLockedExit("west", elevatorLvB1);
        cafeteria.setLockedExit("east", armory);
        cafeteria.setExit("south", lobby);
        
        // Exit from armory:
        armory.setExit("west", cafeteria);
        
        // Exits from storage:
        storage.setExit("west", lobby);
        storage.setLockedExit("south", roomDanger);
        
        // Exits from lobby:
        lobby.setLockedExit("west", elevatorLvB2);
        lobby.setExit("south-west", controlRoom);
        lobby.setExit("east", storage);
        lobby.setExit("north", cafeteria);
        
        // Exits from elevatorLvB2:
        elevatorLvB2.setLockedExit("north", elevatorLvB1);
        elevatorLvB2.setLockedExit("south", elevatorLvB3);
        elevatorLvB2.setExit("east", lobby);
        
        // Exits from elevatorLvB3:
        elevatorLvB3.setLockedExit("north", elevatorLvB2);
        elevatorLvB3.setExit("east", controlRoom);
        
        // Exits from controlRoom:
        controlRoom.setLockedExit("west", elevatorLvB3);
        controlRoom.setExit("north-east", lobby);
        controlRoom.setLockedExit("east", roomDanger);
        
        // Exits from roomDanger:
        roomDanger.setExit("west", controlRoom);
        roomDanger.setExit("north", storage);
        
        currentRoom = lobby;  // start game in the Lobby
        
        
        // Define and initialise items
        
        // Portable items:
        Key key = new Key();
        HazmatSuit hazmatSuit = new HazmatSuit();
        Item biscuit = new Item("biscuit", 2 , true, "Hint: who might be hungry?");
        
        // Non-portable items:
        Item padlock = new Item("padlock", 100 , false, "Do you have a key?");
        Item teleporter = new Item("teleporter", 100, false, "A strange teleportation device, perhaps you could type 'teleport'?");
        
        // Initialise default placements of items in rooms
        lobby.addItem(biscuit);
        armory.addItem(hazmatSuit);
        storage.addItem(key);
        controlRoom.addItem(padlock);
        roomDanger.addItem(teleporter);
    }
    
    /**
     *  Unlock all locked doors.
     */
    public void unlockDoors()
    {
        doorsUnlocked= true;
        System.out.println("All previously locked doors have now been unlocked...");
        System.out.println("Beware! It has been released-");
        System.out.println("Scream and run.");
        System.out.println("<<Objective>>: Reach Decontamination Chamber");
    }
    
    /**
     * Move monster 'it' once after each player move
     */
    private void moveMonster()
    {
        if (!doorsUnlocked || monsterRetreated)
        {
            return;                 // monster does not advance to next step if doors are locked, or if it has retreated to tunnel
        }
        else
        {
            it.move();
        }
    }
    
    /**
     * Return room occupied by monster.
     * This is the default movement sequence of 'it', unless monsterRetreated condition triggers prematurely
     */
    private Room getMonsterRoom()
    {
        switch (it.getStage())
        {
            case 0:
                return roomDanger;
            case 1:
                return controlRoom;
            case 2:
                return elevatorLvB3;
            case  3:
                return elevatorLvB2;
            case 4:
                return lobby;
            case 5:
                return cafeteria;
            case 6:
                return elevatorLvB1;
            case 7:
                return tunnel;
            default:
                return tunnel;
        }
    }
    
    /**
     * Print monster location.
     */
    private void showMonsterLocation()
    {
        //Prevent revealing monster location before doors unlock
        if(!doorsUnlocked)
        {
            return;
        }
        
        //If monster retreats, stop showing its location
        if(monsterRetreated)
        {
            return;
        }
        System.out.println("'It' is currently " + getMonsterRoom().getShortDescription());
    }
    
    /**
     * Trigger encounter between the player and monster
     * Called when player enters room occupied by monster
     */
    private void monsterEncounter()
    {
        //Special encounter is triggered only in tunnel
        if (currentRoom == tunnel)
        {
            if (rufus.isFollowing())
            {
                System.out.println("The creature leaps out from the tunnel roof.");
                System.out.println("Rufus charges forward...");
                System.out.println("After a fierce exchange, the creature is defeated, melting into thick, black goo.");
                System.out.println("The path to the Decontamination chamber is wide open."); 
            }
            else
            {
            System.out.println("Something stalks you in the shadows.");
            System.out.println("The creature jumps-");
            System.out.println("You are devoured.");
            loseGame();
            }
            return;
        }
        
        //Rufus protects player
        if (rufus.isFollowing())
        {
            System.out.println("Rufus stands between you and 'it'.");
            System.out.println("The creature hesitates, then scurries away.");
            System.out.println("<<Good Karma>>: Rufus has just saved your life.");
            
            it.retreatToTunnel();       //teleport monster to tunnel for second encounter
            monsterRetreated = true;
        }
            //Rufus is not here to protect player
        else    
        {
            System.out.println("It emerges from the depths of darkness.");
            System.out.println("You are given no time to react.");
            System.out.println("You are devoured.");
            loseGame();
        }
    }
    
    /**
     * Check whether monster is currently in same room as player
     */
    private boolean monsterInRoom()
    {
        return currentRoom == getMonsterRoom();
    }
    
    /**
     * Define Rufus state
     */
    private void checkRufus()
    {
        if (currentRoom == cafeteria)
        {
            if (!rufus.isFollowing())
            {
                System.out.println("A dog, Rufus, is sitting here.");
                System.out.println("'Woof woof!'");
            }
        }
        
        if (rufus.isFollowing())
        {
            System.out.println("Rufus is following you.");
        }
    }
    
    /**
     * Calculate total weight of items carried.
     */
    private int getCurrentWeight()
    {
        int total = 0;
        
        for (Item item : inventory)
        {
            total += item.getWeight();
        }
        return total;
    }
    
    /**
     * 
     */
    public void setHazmatSuitEquipped(boolean equipped)
    {
        hazmatSuitEquipped = equipped;
    }
    
    /**
     * 
     */
    public boolean isHazmatSuitEquipped()
    {
        return hazmatSuitEquipped;
    }
    
    /**
     *  Main play routine.  Loops until end of play.
     */
    public void play() 
    {            
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.
                
        boolean finished = false;
        while (! finished && !gameOver) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
    }

    /**
     * Print out the opening message for the player.
     */
    private void printWelcome()
    {
        System.out.println("Welcome to Nuclear Aftermath");
        System.out.println("It is the year 2094...");
        System.out.println("10 weeks after the nuclear war.");
        System.out.println("You are inside a fallout bunker. Radiation levels are now low enough for you to exit.");
        System.out.println("Find your way out, the exit is through the Decontamination Chamber.");
        System.out.println("Good luck, you will need it. \n *************************");
        System.out.println("Type 'help' if you need help. \n *************************");
        System.out.println(currentRoom.getLongDescription());
    }
    
    /**
     * Given a command, process (that is: execute) the command.
     * @param command The command to be processed.
     * @return true If the command ends the game, false otherwise.
     */
    private boolean processCommand(Command command) 
    {
        boolean wantToQuit = false;

        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        String commandWord = command.getCommandWord();
        if (commandWord.equals("help")) {
            printHelp();
        }
        else if (commandWord.equals("go")) {
            goRoom(command);
        }
        else if (commandWord.equals("quit")) {
            wantToQuit = quit(command);
        }
        else if (commandWord.equals("take")) {
            takeItem(command);
        }
        else if (commandWord.equals("drop")) {
            dropItem(command);
        }
        else if (commandWord.equals("inventory")) {
            showInventory();
        }
        else if (commandWord.equals("back")) {
            goBack();
        }
        else if (commandWord.equals("use")) {
            useItem(command);
        }
        else if (commandWord.equals("wear")) {
            wearItem(command);
        }
        else if (commandWord.equals("give")) {
            giveItem(command);
        }
        else if (commandWord.equals("teleport")) {
            teleport(command);
        }
             
        // else: command not recognised.
        return wantToQuit;
    }
    

    // implementations of user commands:

    /**
     * Print out some help information.
     * Print a message, then list valid command words.
     */
    private void printHelp() 
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("It lingers still, in the depths of the unknown...");
        System.out.println("Your command words are:");
        parser.showCommands();
    }
    
    /**
     * Print when game is won
     */
    private void winGame()
    {
        System.out.println("You have safely left the bunker.");
        System.out.println("A world of endless possibilities lies ahead...");
        System.out.println("YOU WIN!");
        gameOver= true;
    }
    
    /**
     * Print when game is lost, after specific losing ending
     */
    private void loseGame()
    {
        System.out.println("You die.");
        System.out.println("GAME OVER");
        gameOver= true;
    }
    
    /** 
     * Execute whenever entering a new room, via goRoom or goBack
     */
    private void enterRoom()
    {
        /**
         * Step 1: 
         * Player has moved into currentRoom
         * Check whether monster was already in this room, before it gets a chance to move
         */
        if (doorsUnlocked && monsterInRoom())
        {
            monsterEncounter();
            /**
             * if the encounter caused death, end game prematurely.
             */
            if(gameOver)
            {
                return;
            }
        }
        /**
         * Step 2:
         * Monster moves afterwards
         */
        moveMonster();
        
        /**
         * Step 3:
         * Display room information
         */
        System.out.println(currentRoom.getLongDescription());
        checkRufus();               // check whether rufus is with player
        
        if(doorsUnlocked)
        {
            showMonsterLocation();  // only display monster location after doors have been unlocked
        }
    }
    
    /** 
     * Try to go in one direction. If there is an exit, enter the new
     * room, otherwise print an error message.
     */
    private void goRoom(Command command) 
    {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("Go where?");
            return;
        }
        String direction = command.getSecondWord();
        
        // Check whether the exit is locked
        if (currentRoom.isExitLocked(direction) && !doorsUnlocked)
        {
            System.out.println("This door is locked.");
            System.out.println("Hint: Check the control room.");
            return;
        }
        
        // Try to leave current room.
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            roomHistory.push(currentRoom);              // stores current room before moving to the next 
            currentRoom = nextRoom;
        }
        
        // trigger check for monster and rufus
        enterRoom();
        
        // Check win/lose conditions
        if(currentRoom == outside)
        {
            if (isHazmatSuitEquipped())
            {
                winGame();
            }
            else
            {
                System.out.println("Your bare skin cannot handle the radiation outside.");
                System.out.println("Did you forget something?");
                loseGame();
            }
            return;
        }
    }
    
    /**
     * Return player to previous room
     */
    private void goBack()
    {
        // Check whether previous rooms exist
        if (roomHistory.empty()) 
        {
            System.out.println("There is nowhere to go back to...");
            return;
        }
        
        // If they exist:
        currentRoom = roomHistory.pop();     // Return to previous room
        enterRoom();                         // Trigger check for rufus and monster positions when moving back a room
    }
    
    /**
     * Pick up item from current room.
     */
    private void takeItem(Command command)
    {
        // Check player command gives second word (item to pick up)
        if (!command.hasSecondWord())
        {
            System.out.println("Take what?");
            return;
        }
        
        // Assign name of item to second word of player command
        String itemName = command.getSecondWord();
        
        Item item = currentRoom.findItem(itemName);
        
        // Check whether item can be acquired by player using the 3 following conditions: 
        
        // Check item is indeed in room
        if (item == null)
        {
            System.out.println("Item not here!");
            return;
        }
        
        // Prevent letting player pick up non-portable item
        if (!item.isPortable())
        {
            System.out.println("This item is not portable.");
            return;
        }
        
        // Prevent letting player exceed max weight portable
        if (getCurrentWeight() + item.getWeight() > MAX_WEIGHT)
        {
            System.out.println("This is too heavy, check your weight limit.");
            return;
        }
        
        // If item is in room, portable, and within max weight:
        // Call takeItem() to pick up item
        // Add item to inventory
        inventory.add(item);
        // Remove item from room (it has been picked up)
        currentRoom.removeItem(item);
        // Print message to user indicating success of method, i.e. item was picked up
        System.out.println("Picked up " + item.getName());
    }
    
    /**
     * Drop item into current room.
     */
    private void dropItem(Command command)
    {
        if (!command.hasSecondWord())
        {
            System.out.println("Take what?");
            return;
        }
    String itemName = command.getSecondWord();
    Item itemToDrop = null;
    
    for (Item item : inventory)
    {
        if (item.getName().equalsIgnoreCase(itemName))
        {
            itemToDrop = item;
        }
    }
    
    if (itemToDrop == null)
    {
        System.out.println("You are not carrying this item.");
        return;
    }
    inventory.remove(itemToDrop);
    currentRoom.addItem(itemToDrop);
    
    System.out.println("Dropped " + itemToDrop.getName());
    }
    
    /**
     * Use item on target.
     */
    private void useItem(Command command)
    {
        if (!command.hasSecondWord())
        {
            System.out.println("Use what?");
            return;
        }
        String itemName = command.getSecondWord();
        
        // Hazmat suit does not require a target
        if (itemName.equalsIgnoreCase("hazmatsuit"))
        {
            for (Item item: inventory)
            {
                if (item.getName().equalsIgnoreCase("hazmatsuit"))
                {
                    item.use(this, null);
                    return;
                }
            }
            System.out.println("You don't seem to have this item.");
            return;
        }
        
        if (!command.hasThirdWord())
        {
            System.out.println("Use item on what?");
            return;
        }
        String target = command.getThirdWord();
        
        for (Item item : inventory)
        {
            if(item.getName().equalsIgnoreCase(itemName))
            {
                item.use(this,target);
                return;
            }
        }
        System.out.println("You don't seem to have this item.");
    }
    
    /**
     * Equip wearable items (hazmatsuit)
     */
        private void wearItem(Command command)
        {
            if (!command.hasSecondWord())
            {
                System.out.println("Wear what?");
                return;
            }
            String itemName = command.getSecondWord();
            
            for (Item item : inventory)
            {
                if (item.getName().equalsIgnoreCase(itemName))
                {
                    item.use(this,null);
                    return;
                }
            }
            System.out.println("You are not carrying that item");
        }
    
    /**
     *  Give an item to a character (biscuit to rufus)
     */
    private void giveItem(Command command)
    {
        if (!command.hasSecondWord())
        {
            System.out.println("Give what?");
            return;
        }
        
        if (!command.hasThirdWord())
        {
            System.out.println("Give it to whom?");
            return;
        }
        String itemName = command.getSecondWord();
        String targetName = command.getThirdWord();
        
        if (itemName.equalsIgnoreCase("biscuit") && targetName.equalsIgnoreCase("rufus") && currentRoom == cafeteria)
        {
            Item biscuit = null;
            
            for (Item item : inventory)
            {
                if (item.getName().equalsIgnoreCase("biscuit"))
                {
                    biscuit = item;
                }
            }
            
            if (biscuit == null)
            {
                System.out.println("You don't have a biscuit!");
                return;
            }
            inventory.remove(biscuit);
            rufus.feed();
            return;
        }
        //else: 
        System.out.println("Nothing happens");
    }
    
    /**
     * Display all items currently carried and their total weight out of maximum portable weight.
     */
    private void showInventory()
    {
        if (inventory.isEmpty())
        {
            System.out.println("Inventory is empty.");
            return;
        }
        
        System.out.println("Inventory: ");
        
        for (Item item : inventory)
        {
            System.out.println(item.getName());
        }
        
        System.out.println("Weight: " + getCurrentWeight() + "/" + MAX_WEIGHT);
    }
    
    /**
     * Teleporter device found in Room???
     * Teleports player to random room
     */
    private void teleport(Command command)
    {
        //Teleporter fixed in Room???
        if (currentRoom != roomDanger)
        {
            System.out.println("There is no teleporter here.");
            return;
        }
        Room[] destinations = {
            lobby, cafeteria, armory, storage, controlRoom, elevatorLvB1, elevatorLvB2, elevatorLvB3
        };
        Room destination;
        
        do
        {
            destination = destinations[random.nextInt(destinations.length)];
        }
        while (destination == currentRoom);
        currentRoom = destination;
        System.out.println("The strange object emits an ethereal glow...");
        System.out.println("You find yourself in another place.");
        System.out.println(currentRoom.getLongDescription());
        checkRufus();
        
        if(doorsUnlocked)
        {
            showMonsterLocation();
        }
    }
    
    /** 
     * "Quit" was entered. Check the rest of the command to see
     * whether we really quit the game.
     * @return true, if this command quits the game, false otherwise.
     */
    private boolean quit(Command command) 
    {
        if(command.hasSecondWord()) {
            System.out.println("Just enter 'quit'. ");
            return false;
        }
        else {
            return true;  // signal that we want to quit
        }
    }
}
