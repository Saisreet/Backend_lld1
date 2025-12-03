package InventoryMangmentSystem;

import java.util.LinkedList;

public class RecentlyViewedItems {
    private LinkedList<Item> recentlyViewedItems ;
    private  int MAX_SIZE=3;

    public RecentlyViewedItems(){
       this.recentlyViewedItems=new LinkedList<>();
    }
    public void addRecentlyViewedItem(Item item){
        recentlyViewedItems.remove(item);
        recentlyViewedItems.add(item);

        if(recentlyViewedItems.size() > MAX_SIZE){
                recentlyViewedItems.removeFirst();
        }
    }

}
