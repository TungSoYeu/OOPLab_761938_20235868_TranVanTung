package hust.soict.dsai.aims.screen.customer.store;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.screen.customer.controller.ViewStoreController;
import hust.soict.dsai.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Store store = new Store();
        Cart cart = new Cart();
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        Book book = new Book("Clean Code", "Programming", 30.50f);
        book.addAuthor("Robert C. Martin");
        store.addMedia(book);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/hust/soict/dsai/aims/screen/customer/view/Store.fxml"));
        loader.setControllerFactory(controllerClass -> new ViewStoreController(store, cart));
        Parent root = loader.load();
        stage.setTitle("Test View Store");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
