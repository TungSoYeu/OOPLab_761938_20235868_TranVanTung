package hust.soict.dsai.aims.screen.customer.controller;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ItemController {
    private Media media;
    private Cart cart;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblCost;

    @FXML
    private Button btnPlay;

    public void setData(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        lblTitle.setText(media.getTitle());
        lblCost.setText(String.format("%.2f $", media.getCost()));
        btnPlay.setVisible(media instanceof Playable);
        btnPlay.setManaged(media instanceof Playable);
    }

    @FXML
    private void btnAddToCartClicked(ActionEvent event) {
        if (media != null && cart != null) {
            cart.addMedia(media);
        }
    }

    @FXML
    private void btnPlayClicked(ActionEvent event) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException exception) {
                showError(exception);
            }
        }
    }

    private void showError(PlayerException exception) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Player error");
        alert.setHeaderText("Cannot play media");
        alert.setContentText(exception.getMessage());
        alert.showAndWait();
    }
}
