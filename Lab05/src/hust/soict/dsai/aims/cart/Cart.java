package hust.soict.dsai.aims.cart;

import java.util.Collections;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

public class Cart {
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public boolean addMedia(Media media) {
        if (itemsOrdered.contains(media)) {
            System.out.println("The media is already in the cart: " + media.getTitle());
            return false;
        }
        itemsOrdered.add(media);
        System.out.println("The media has been added to the cart: " + media.getTitle());
        return true;
    }

    public boolean removeMedia(Media media) {
        if (!itemsOrdered.contains(media)) {
            System.out.println("The media is not found in the cart: " + media.getTitle());
            return false;
        }
        itemsOrdered.remove(media);
        System.out.println("The media has been removed from the cart: " + media.getTitle());
        return true;
    }

    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public Media findByTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public Media findById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    public int countDvd() {
        int count = 0;
        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                count++;
            }
        }
        return count;
    }

    public void playMedia(String title) throws PlayerException {
        Media media = findByTitle(title);
        if (media == null) {
            System.out.println("No media with title \"" + title + "\" is found in the cart.");
        } else if (media instanceof Playable) {
            ((Playable) media).play();
        } else {
            System.out.println("This media cannot be played: " + media.getTitle());
        }
    }

    public void clear() {
        itemsOrdered.clear();
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        if (itemsOrdered.isEmpty()) {
            System.out.println("The cart is empty.");
        } else {
            for (int i = 0; i < itemsOrdered.size(); i++) {
                System.out.println((i + 1) + ". " + itemsOrdered.get(i));
            }
        }
        System.out.printf("Total cost: %.2f $%n", totalCost());
        System.out.println("***************************************************");
    }
}
