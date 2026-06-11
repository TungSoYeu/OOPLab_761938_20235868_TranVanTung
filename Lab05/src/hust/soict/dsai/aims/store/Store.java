package hust.soict.dsai.aims.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.dsai.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public boolean addMedia(Media media) {
        if (itemsInStore.contains(media)) {
            System.out.println("The media is already in the store: " + media.getTitle());
            return false;
        }
        itemsInStore.add(media);
        System.out.println("The media has been added to the store: " + media.getTitle());
        return true;
    }

    public boolean removeMedia(Media media) {
        if (!itemsInStore.contains(media)) {
            System.out.println("The media is not found in the store: " + media.getTitle());
            return false;
        }
        itemsInStore.remove(media);
        System.out.println("The media has been removed from the store: " + media.getTitle());
        return true;
    }

    public Media searchByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }

    public void printStore() {
        System.out.println("***********************STORE***********************");
        if (itemsInStore.isEmpty()) {
            System.out.println("The store is empty.");
        } else {
            for (int i = 0; i < itemsInStore.size(); i++) {
                System.out.println((i + 1) + ". " + itemsInStore.get(i));
            }
        }
        System.out.println("***************************************************");
    }
}
