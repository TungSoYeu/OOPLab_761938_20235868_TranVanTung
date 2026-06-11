package hust.soict.dsai.aims;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.store.Store;

public class Aims {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Store store = new Store();
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        initializeStore();
        int choice;
        do {
            showMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    viewCart();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu(boolean playable) {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (playable) {
            System.out.println("2. Play");
        }
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println(playable ? "Please choose a number: 0-1-2" : "Please choose a number: 0-1");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter medias in cart");
        System.out.println("2. Sort medias in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void viewStore() {
        int choice;
        do {
            store.printStore();
            storeMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    showMediaDetails();
                    break;
                case 2:
                    addMediaFromStoreToCart();
                    break;
                case 3:
                    playMediaFromStore();
                    break;
                case 4:
                    viewCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void showMediaDetails() {
        Media media = askStoreMediaByTitle();
        if (media == null) {
            return;
        }
        System.out.println(media);
        int choice;
        do {
            boolean playable = media instanceof Playable;
            mediaDetailsMenu(playable);
            choice = readInt();
            if (choice == 1) {
                addMediaToCart(media);
            } else if (choice == 2 && playable) {
                playMedia(media);
            } else if (choice != 0) {
                System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void addMediaFromStoreToCart() {
        Media media = askStoreMediaByTitle();
        if (media != null) {
            addMediaToCart(media);
        }
    }

    private static void addMediaToCart(Media media) {
        boolean added = cart.addMedia(media);
        if (added && media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in the current cart: " + cart.countDvd());
        }
    }

    private static void playMediaFromStore() {
        Media media = askStoreMediaByTitle();
        if (media == null) {
            return;
        }
        if (media instanceof Playable) {
            playMedia(media);
        } else {
            System.out.println("This media cannot be played: " + media.getTitle());
        }
    }

    private static void updateStore() {
        System.out.println("1. Add a DVD");
        System.out.println("2. Add a book");
        System.out.println("3. Add a CD");
        System.out.println("4. Remove a media");
        System.out.println("0. Back");
        int choice = readInt();
        switch (choice) {
            case 1:
                store.addMedia(createDvdFromInput());
                break;
            case 2:
                store.addMedia(createBookFromInput());
                break;
            case 3:
                store.addMedia(createCdFromInput());
                break;
            case 4:
                Media media = askStoreMediaByTitle();
                if (media != null) {
                    store.removeMedia(media);
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void viewCart() {
        int choice;
        do {
            cart.printCart();
            cartMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    filterCart();
                    break;
                case 2:
                    sortCart();
                    break;
                case 3:
                    removeMediaFromCart();
                    break;
                case 4:
                    System.out.print("Enter media title: ");
                    try {
                        cart.playMedia(scanner.nextLine());
                    } catch (PlayerException exception) {
                        handlePlayerException(exception);
                    }
                    break;
                case 5:
                    System.out.println("An order is created.");
                    cart.clear();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void filterCart() {
        System.out.println("1. Filter by id");
        System.out.println("2. Filter by title");
        int choice = readInt();
        if (choice == 1) {
            System.out.print("Enter id: ");
            Media media = cart.findById(readInt());
            printSearchResult(media);
        } else if (choice == 2) {
            System.out.print("Enter title: ");
            Media media = cart.findByTitle(scanner.nextLine());
            printSearchResult(media);
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void sortCart() {
        System.out.println("1. Sort by title");
        System.out.println("2. Sort by cost");
        int choice = readInt();
        if (choice == 1) {
            cart.sortByTitleCost();
            cart.printCart();
        } else if (choice == 2) {
            cart.sortByCostTitle();
            cart.printCart();
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void removeMediaFromCart() {
        System.out.print("Enter media title: ");
        Media media = cart.findByTitle(scanner.nextLine());
        if (media == null) {
            System.out.println("No media with that title is found in the cart.");
        } else {
            cart.removeMedia(media);
        }
    }

    private static Media askStoreMediaByTitle() {
        System.out.print("Enter media title: ");
        Media media = store.searchByTitle(scanner.nextLine());
        if (media == null) {
            System.out.println("No media with that title is found in the store.");
        }
        return media;
    }

    private static void printSearchResult(Media media) {
        if (media == null) {
            System.out.println("No matching media is found.");
        } else {
            System.out.println(media);
        }
    }

    private static void playMedia(Media media) {
        try {
            ((Playable) media).play();
        } catch (PlayerException exception) {
            handlePlayerException(exception);
        }
    }

    private static void handlePlayerException(PlayerException exception) {
        System.err.println(exception.getMessage());
        System.err.println(exception.toString());
        exception.printStackTrace();
    }

    private static DigitalVideoDisc createDvdFromInput() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Director: ");
        String director = scanner.nextLine();
        System.out.print("Length: ");
        int length = readInt();
        System.out.print("Cost: ");
        float cost = readFloat();
        return new DigitalVideoDisc(title, category, director, length, cost);
    }

    private static Book createBookFromInput() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Cost: ");
        float cost = readFloat();
        Book book = new Book(title, category, cost);
        System.out.print("Authors separated by commas: ");
        String authorsLine = scanner.nextLine();
        for (String author : authorsLine.split(",")) {
            String trimmed = author.trim();
            if (!trimmed.isEmpty()) {
                book.addAuthor(trimmed);
            }
        }
        return book;
    }

    private static CompactDisc createCdFromInput() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Director: ");
        String director = scanner.nextLine();
        System.out.print("Artist: ");
        String artist = scanner.nextLine();
        System.out.print("Cost: ");
        float cost = readFloat();
        CompactDisc cd = new CompactDisc(title, category, director, artist, cost);
        System.out.print("Number of tracks: ");
        int numberOfTracks = readInt();
        for (int i = 0; i < numberOfTracks; i++) {
            System.out.print("Track title: ");
            String trackTitle = scanner.nextLine();
            System.out.print("Track length: ");
            int trackLength = readInt();
            cd.addTrack(new Track(trackTitle, trackLength));
        }
        return cd;
    }

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException exception) {
                System.out.print("Please enter an integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException exception) {
                System.out.print("Please enter a number: ");
            }
        }
    }

    private static void initializeStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);

        Book book = new Book("Clean Code", "Programming", 30.50f);
        book.addAuthor("Robert C. Martin");

        CompactDisc cd = new CompactDisc("Thriller", "Pop", "Quincy Jones", "Michael Jackson", 22.99f);
        cd.addTrack(new Track("Wanna Be Startin' Somethin'", 6));
        cd.addTrack(new Track("Beat It", 4));
        cd.addTrack(new Track("Billie Jean", 5));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book);
        store.addMedia(cd);

        List<Media> polymorphismDemo = new ArrayList<Media>();
        polymorphismDemo.add(dvd1);
        polymorphismDemo.add(book);
        polymorphismDemo.add(cd);
        System.out.println("Polymorphism demo:");
        for (Media media : polymorphismDemo) {
            System.out.println(media.toString());
        }
    }
}
