package InventoryMangmentSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventory <T extends Item> {
    private HashMap<String, T> items;

    public Inventory() {
        items = new HashMap<>();
    }

    public void add(T Item){
      items.put(Item.getName(), Item);
    }

    public  void remove(T Item){
         items.remove(Item.getId());

    }
    public void remove(String ItemId){
        items.remove(ItemId);
    }

    public T getItem(String ItemId){
      return  items.get(ItemId);

    }

    public List<T> getAllItems(){
        return new ArrayList<>(items.values());
    }

}
