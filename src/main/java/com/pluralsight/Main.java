package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();
        assets.add(new House("my house", "10/28/2025", 500000.32, "32 Board St", 4, 1000, 60));
        assets.add(new House("friend's house", "10/28/2025", 500000.32, "32 Board St", 4, 1000, 60));
        assets.add(new Vehicle("my car", "10/28/2025", 4540000.32, "Toyota", 2, 10007));
        assets.add(new Vehicle("my jeep", "10/28/2025", 500000.32, "Jeep", 10, 100009));
        //assets.add(new Asset("my jeep", "10/28/2025")); //error since abstract class
        assets.add(new Cash("my money", "10/28/2025", 323, 15));

        for(Asset asset : assets){
            System.out.println("Description: " + asset.getDescription() + "\nDate Required: " + asset.getDateAcquired() + "\nOriginal Cost: " + asset.getValue());
            if(asset instanceof House){
                System.out.println("Address: " + ((House) asset).getAddress());
            }
            else if(asset instanceof Vehicle){
                System.out.println("Make model: " + ((Vehicle) asset).getMakeModel());
            }
            else if(asset instanceof Cash){
                System.out.println("Cash: " + ((Cash) asset).getAmount());
            }
        }
    }
}
