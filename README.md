Game: Nuclear Aftermath 


A text-based adventure game set in an underground fallout bunker in 2094, built in Java using Object-Oriented Programming principles.

About the Game:

Ten weeks after a devastating nuclear war, you find yourself trapped in a labyrinthine bunker. Your goal is to navigate through rooms, manage your inventory, interact with characters, solve puzzles, and safely reach the **Decontamination Chamber** to escape outside.

Key Features: 
* **Custom Map & Exploration:** Traverse 12 interconnected rooms, elevators, and corridors.
* **Inventory Management:** Limited weight capacity (max weight: 10) requiring strategic choices on what items to carry.
* **Dynamic NPCs:** 
  * **Rufus the Dog:** Can be befriended with a biscuit to follow the player and protect them from danger.
  * **The Monster ("it"):** Unlocked during gameplay, creating a high-stakes ticking clock mechanic.
* **Puzzles & Interactive Environment:** Find keys, unlock control room security gates, equip hazmat suits for radiation protection, and utilize a random teleporter.
* **Expanded Parser:** Supports complex three-word commands (e.g., `give biscuit rufus`).

Technical Details: 
* **Language**: Java (BlueJ)
* **Architecture:** Object-Oriented Design with strong cohesion and low coupling across `Game`, `Room`, `Item`, `Dog`, and `Monster` classes.
* **Data Structures:** Utilizes `ArrayList`, `HashMap`, and `Stack` (for tracking room traversal history and enabling the `back` command).

How to Play: 
1. Download the `PPA1.jar` file from this repository.
2. Ensure you have Java installed on your machine.
3. Run the `.jar` file or open the project source files directly inside BlueJ to explore the code.
