package hust.soict.dsai.aims.screen.customer.controller;

import java.io.IOException;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ViewStoreController {
    private static final String CART_FXML = "/hust/soict/dsai/aims/screen/customer/view/Cart.fxml";
    private static final String ITEM_FXML = "/hust/soict/dsai/aims/screen/customer/view/Item.fxml";
    private static final int ITEMS_PER_ROW = 3;

    private final Store store;
    private final Cart cart;

    @FXML
    private GridPane gridPane;

    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    private void initialize() {
        int column = 0;
        int row = 0;

        for (Media media : store.getItemsInStore()) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource(ITEM_FXML));
                AnchorPane anchorPane = loader.load();
                ItemController itemController = loader.getController();
                itemController.setData(media, cart);
                gridPane.add(anchorPane, column, row);

                column++;
                if (column == ITEMS_PER_ROW) {
                    column = 0;
                    row++;
                }
            } catch (IOException exception) {
                throw new IllegalStateException("Cannot load store item view.", exception);
            }
        }
    }

    @FXML
    private void btnViewCartPressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(CART_FXML));
            loader.setControllerFactory(controllerClass -> new CartController(store, cart));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot open cart screen.", exception);
        }
    }
}
