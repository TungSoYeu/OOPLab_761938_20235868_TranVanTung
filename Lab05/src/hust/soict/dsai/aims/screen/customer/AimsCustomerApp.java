package hust.soict.dsai.aims.screen.customer;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.screen.customer.controller.ViewStoreController;
import hust.soict.dsai.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AimsCustomerApp extends Application {
    private final Store store = new Store();
    private final Cart cart = new Cart();

    @Override
    public void start(Stage stage) throws Exception {
        initializeStore();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/Store.fxml"));
        loader.setControllerFactory(controllerClass -> new ViewStoreController(store, cart));
        Parent root = loader.load();
        stage.setTitle("AIMS Customer");
        stage.setScene(new Scene(root));
        stage.show();
    }

    private void initializeStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "Ron Clements", 90, 18.99f);

        Book book1 = new Book("Clean Code", "Programming", 30.50f);
        book1.addAuthor("Robert C. Martin");
        Book book2 = new Book("Effective Java", "Programming", 45.00f);
        book2.addAuthor("Joshua Bloch");

        CompactDisc cd = new CompactDisc("Thriller", "Pop", "Quincy Jones", "Michael Jackson", 22.99f);
        cd.addTrack(new Track("Wanna Be Startin' Somethin'", 6));
        cd.addTrack(new Track("Beat It", 4));
        cd.addTrack(new Track("Billie Jean", 5));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(book1);
        store.addMedia(book2);
        store.addMedia(cd);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
