package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import hust.soict.dsai.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public void addMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            itemsInStore.add(media);
            System.out.println("The media has been added to the store");
        } else {
            System.out.println("The media is already in the store");
        }
    }

    public void removeMedia(Media media) {
        if (itemsInStore.contains(media)) {
            itemsInStore.remove(media);
            System.out.println("The media has been removed from the store");
        } else {
            System.out.println("The media is not in the store");
        }
    }

    public void print() {
        System.out.println("***********************STORE***********************");
        System.out.println("Items in store:");
        int i = 1;
        for (Media item : itemsInStore) {
            System.out.println(i + ". " + item.toString());
            i++;
        }
        System.out.println("***************************************************");
    }

    public Media getMedia(String title) {
        for (Media item : itemsInStore) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }
}
