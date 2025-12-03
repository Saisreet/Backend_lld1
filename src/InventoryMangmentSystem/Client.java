package InventoryMangmentSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Client {
    public static void main(String[] args) {
        List<Item> items = new ArrayList<>();

        items.add(new Electronic("E1" , "Laptop" , 5.0, 5 , 24));
        items.add(new Clothing("C1", "T-Shirt", 10.0, 19, "M"));
        items.add(new Book("B1" , "Java" , 25.0, 4 , "Jhon"));


        System.out.println("items List");
        for(Item item: items){
           System.out.println(item.getName());
       }
        Collections.sort(items);
        System.out.println("sorted items List");
        for(Item item: items){
            System.out.println(item.getName());
        }
        //inventory class:
        Inventory<Electronic> electronicInventory = new Inventory<>();
        electronicInventory.add(new Electronic("E1" , "Laptop" , 5.0, 5 , 24));
        electronicInventory.add(new Electronic("E2", "T-Shirt", 10.0, 19, 2));
        electronicInventory.add(new Electronic("E3" , "Java" , 25.0, 4 , 3));

        Inventory<Clothing> clothingInventory = new Inventory<>();
        Inventory<Book> bookInventory = new Inventory<>();
        Inventory<Item> itemInventory = new Inventory<>();

        //recentlyVieweditem:

        Item item1= new Electronic("E1" , "Laptop" , 5.0, 5 , 24);
        Item item2= new Electronic("E1" , "Mobile" , 5.0, 5 , 24);
        Item item3= new Electronic("E1" , "Watch" , 5.0, 5 , 24);
        Item item4= new Electronic("E1" , "Ipad" , 5.0, 5 , 24);
        Item item5= new Electronic("E1" , "Speaker" , 5.0, 5 , 24);

        RecentlyViewedItems recentlyViewedItems = new RecentlyViewedItems();

        recentlyViewedItems.addRecentlyViewedItem(item3);
        recentlyViewedItems.addRecentlyViewedItem(item1);
        recentlyViewedItems.addRecentlyViewedItem(item5);


        List<Item> recentlyViewedItemList = recentlyViewedItems.getRecentlyViewedItems();
        for(Item item: recentlyViewedItemList){
            System.out.println(item.getName());
        }



    }
}
