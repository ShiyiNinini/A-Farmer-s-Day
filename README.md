# FIT2099 Assignment (Semester 1, 2025)

```
`7MM"""YMM  `7MMF'      `7MM"""Yb. `7MM"""YMM  `7MN.   `7MF'    MMP""MM""YMM `7MMF'  `7MMF'`7MMF'`7MN.   `7MF' .g8"""bgd  
  MM    `7    MM          MM    `Yb. MM    `7    MMN.    M      P'   MM   `7   MM      MM    MM    MMN.    M .dP'     `M  
  MM   d      MM          MM     `Mb MM   d      M YMb   M           MM        MM      MM    MM    M YMb   M dM'       `  
  MMmmMM      MM          MM      MM MMmmMM      M  `MN. M           MM        MMmmmmmmMM    MM    M  `MN. M MM           
  MM   Y  ,   MM      ,   MM     ,MP MM   Y  ,   M   `MM.M           MM        MM      MM    MM    M   `MM.M MM.    `7MMF'
  MM     ,M   MM     ,M   MM    ,dP' MM     ,M   M     YMM           MM        MM      MM    MM    M     YMM `Mb.     MM  
.JMMmmmmMMM .JMMmmmmMMM .JMMmmmdP' .JMMmmmmMMM .JML.    YM         .JMML.    .JMML.  .JMML..JMML..JML.    YM   `"bmmmdPY  
```

The contribute log
https://docs.google.com/spreadsheets/d/1oxqJv_Z7RoSG4kZXJa6KOeflKH0wfnQt4D8eMA2q6mw/edit?gid=1582995291#gid=1582995291

Add the affection rating system to NPCs:
1. Add a favourability value to Sellen, Kale and display it with the current health point in each round. The initial value is 0.
2. When a player takes and gives them OmenSheepEgg from the inventory, their favourability to the player will increase by 20 points. When the Broadsword, DragonslayerGreatsword is given, the favourability will increase by 50 points.
When the player is taken out of the inventory and given GoldenEgg, their favourability to the player decreases by 30 points, and when they are given katana, their favourability to the player decreases by 10 points.
These items should be removed from the eventory after they are taken out of the inventory. 
3. The level of favourability can be negative, with an upper limit of 100 points and a lower limit of -100 points.
4. When the player is near Sellen, Kale, there should be an option in the menu to give away items, giving away items will show the TRADABLE items that can be given away in the inventory, and you can choose which item to give away, in a similar way to LitstenToAction, which creates a GiveToAction for the giving away action.
5. Immediately after gifting an item, determine how much the favourability of the item is increased or decreased and update the menu in time.
6. Create FavorabilityNPC extends NPC, Sellen and Kale belong to the subclass of FavorabilityNPC, FavorabilityNPC needs to access the Favorability interface, which contains the methods of getting and modifying favorability, and the methods of checking whether it is the upper limit of favorability or not. 
7. Add TRADABLE to enum Status, add this.addCapability(Status.TRADABLE) to OmenSheepEgg, Broadsword, DragonslayerGreatsword, GoldenEgg and Katana.

Approved by Umi and Chong (28/05/2025) - REQ3 only

REQ4

Players can plant fruit trees on the land. There are three types of fruit trees available here: apple trees, banana trees, and pear trees.

Players need to fight creatures to obtain seeds. When an Omen Sheep is killed, an apple tree seed will drop at its original location. Similarly, banana tree seeds can be obtained by killing spirit goats, and pear tree seeds can be obtained by killing golden beetles.

Players can plant fruit tree seeds. Planting an apple tree consumes 15 stamina, planting a banana tree consumes 30 stamina, and planting a pear tree consumes 35 stamina. After planting, fruit trees need to be watered to promote growth and fruiting. Players need to use a watering can to water the fruit trees. Watering cans must be purchased, and only Kale sells them for 250 runes.

Since the type of fruit tree is set so that actors cannot stand on it, players can water the fruit tree from any of the eight positions around it.

After a certain number of waterings, fruit trees will bear fruit. Apple trees need to be watered twice, banana trees four times, and pear trees three times. The only way to harvest the fruit after it has ripened is to use an axe to cut down the tree. Axes must also be purchased, and are only sold by Sellen for 200 runes, with each purchase reducing stamina by 20.

Similar to watering, players can cut down trees in eight surrounding locations, including fruit trees that are not bearing fruit. Each time a tree is cut down, a certain amount of stamina is consumed: apple trees consume 30 stamina, banana trees consumption 75 and a spirite goat will appear around the player, and pear trees consumption 50.

The fruits farmer collect are edible, and each fruit has different effects. Eating an apple restores 10 HP and increases stamina by 20. Bananas increase stamina by 50 and maximum HP by 20. Pears restore 35 stamina.


[Approved by Umi and Chong - REQ4]